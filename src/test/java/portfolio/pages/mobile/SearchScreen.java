package portfolio.pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public final class SearchScreen extends BaseMobileScreen {
    static final By SEARCH_INPUT = id("search_src_text");
    // Current app uses AndroidX SearchView; this fallback is intentionally limited to its editor.
    static final By SEARCH_INPUT_FALLBACK = By.xpath(
        "//*[@resource-id='" + portfolio.config.TestConfig.required("mobile.appPackage")
            + ":id/search_cab_view']//android.widget.EditText");
    private static final String APP = portfolio.config.TestConfig.required("mobile.appPackage");

    public SearchScreen(AndroidDriver driver) { super(driver); }

    public SearchScreen waitUntilReady() {
        visible(SEARCH_INPUT, SEARCH_INPUT_FALLBACK);
        return this;
    }

    public boolean isSearchInputVisible() {
        return visibleNow(SEARCH_INPUT, SEARCH_INPUT_FALLBACK).isPresent();
    }

    public void searchFor(String query) {
        WebElement input = visible(SEARCH_INPUT, SEARCH_INPUT_FALLBACK);
        input.click();
        input.clear();
        input.sendKeys(query);
        wait.until(d -> visibleNow(SEARCH_INPUT, SEARCH_INPUT_FALLBACK)
            .map(e -> query.equals(e.getText())).orElse(false));
    }

    public String query() {
        return visible(SEARCH_INPUT, SEARCH_INPUT_FALLBACK).getText();
    }

    private By[] resultLocators(String title) {
        String q = xpathLiteral(title);
        // Old XML list and current Jetpack Compose list both supported.
        // Match the exact title, never the entered text in the editor.
        return new By[] {
            By.xpath("//*[@resource-id='" + APP + ":id/page_list_item_title' and @text=" + q + "]"),
            By.xpath("//*[@resource-id='" + APP + ":id/fragment_search_results']"
                + "//*[@text=" + q + " or @content-desc=" + q + "]"),
            By.xpath("//*[starts-with(@resource-id,'search_list') or "
                + "contains(@resource-id,':id/search_list')]"
                + "//*[@text=" + q + " or @content-desc=" + q + "]"),
            // Accessibility fallback for builds in which the Compose container id is not exposed.
            By.xpath("//*[(@class='android.widget.TextView' or @class='android.view.View') "
                + "and (@text=" + q + " or @content-desc=" + q + ") "
                + "and not(ancestor::*[@resource-id='" + APP + ":id/search_panel_recent'])]")
        };
    }

    public String resultTitle(String title) {
        WebElement result = visible(resultLocators(title));
        String text = result.getText();
        return text.isBlank() ? result.getAttribute("content-desc") : text;
    }

    public ArticleScreen openArticle(String title) {
        visible(resultLocators(title)).click();
        return new ArticleScreen(driver).waitUntilReady();
    }
}
