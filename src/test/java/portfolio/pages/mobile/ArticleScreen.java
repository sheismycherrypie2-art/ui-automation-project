package portfolio.pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public final class ArticleScreen extends BaseMobileScreen {
    private static final By ARTICLE_WEBVIEW = id("page_web_view");
    private static final By ARTICLE_WEBVIEW_CLASS = By.className("android.webkit.WebView");
    private static final By ARTICLE_ACTIONS = id("page_actions_tab_layout");
    private static final String APP = portfolio.config.TestConfig.required("mobile.appPackage");

    public ArticleScreen(AndroidDriver driver) { super(driver); }

    public ArticleScreen waitUntilReady() {
        visible(ARTICLE_WEBVIEW, ARTICLE_WEBVIEW_CLASS);
        visible(ARTICLE_ACTIONS);
        return this;
    }

    public boolean articleVisible() {
        return visibleNow(ARTICLE_WEBVIEW, ARTICLE_WEBVIEW_CLASS).isPresent()
            && visibleNow(ARTICLE_ACTIONS).isPresent();
    }

    public String heading(String expectedTitle) {
        String title = xpathLiteral(expectedTitle);
        // The article title is rendered by the page WebView, not the result list.
        By insideArticle = By.xpath(
            "//*[(@resource-id='" + APP + ":id/page_web_view' or @class='android.webkit.WebView')]"
                + "//*[@text=" + title + " or @content-desc=" + title + "]");
        By webviewTitle = By.xpath(
            "//*[(@resource-id='" + APP + ":id/page_web_view' or @class='android.webkit.WebView')"
                + " and (@text=" + title + " or @content-desc=" + title + ")]");
        By legacyHeading = By.xpath("//*[@resource-id='" + APP
            + ":id/view_page_title_text' and @text=" + title + "]");
        WebElement element = visible(insideArticle, legacyHeading, webviewTitle);
        String text = element.getText();
        return text.isBlank() ? element.getAttribute("content-desc") : text;
    }
}
