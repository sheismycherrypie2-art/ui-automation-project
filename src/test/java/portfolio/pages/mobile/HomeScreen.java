package portfolio.pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;

public final class HomeScreen extends BaseMobileScreen {
    private static final By MAIN_TOOLBAR = id("main_toolbar");
    private static final By SEARCH_BAR = id("search_text_view");
    private static final By SEARCH_LABEL = By.xpath("//*[@text='Search Wikipedia' or @content-desc='Search Wikipedia']");
    private static final By SEARCH_NAV_TEXT = By.xpath("//*[@text='Search']");
    private static final By SEARCH_NAV_ACCESSIBILITY = AppiumBy.accessibilityId("Search");

    public HomeScreen(AndroidDriver driver) { super(driver); }

    public HomeScreen waitUntilReady() {
        try {
            visible(MAIN_TOOLBAR, SEARCH_BAR, SEARCH_LABEL, SEARCH_NAV_ACCESSIBILITY,
                SEARCH_NAV_TEXT, SearchScreen.SEARCH_INPUT, SearchScreen.SEARCH_INPUT_FALLBACK);
            return this;
        } catch (TimeoutException e) {
            throw new IllegalStateException(
                "Wikipedia home/search not available. Complete onboarding manually, set English "
                    + "as the Wikipedia content and Android UI language, close popups and start again.", e);
        }
    }

    public boolean isReady() {
        return visibleNow(MAIN_TOOLBAR, SEARCH_BAR, SEARCH_LABEL, SEARCH_NAV_ACCESSIBILITY,
            SEARCH_NAV_TEXT, SearchScreen.SEARCH_INPUT, SearchScreen.SEARCH_INPUT_FALLBACK).isPresent();
    }

    public SearchScreen openSearch() {
        if (visibleNow(SearchScreen.SEARCH_INPUT, SearchScreen.SEARCH_INPUT_FALLBACK).isEmpty()) {
            var entry = visibleNow(SEARCH_BAR, SEARCH_LABEL);
            if (entry.isPresent()) {
                entry.get().click();
            } else {
                visible(SEARCH_NAV_ACCESSIBILITY, SEARCH_NAV_TEXT).click();
                // Some versions open a search tab, others open the search editor immediately.
                var next = visible(SearchScreen.SEARCH_INPUT, SearchScreen.SEARCH_INPUT_FALLBACK,
                    SEARCH_BAR, SEARCH_LABEL);
                if (visibleNow(SearchScreen.SEARCH_INPUT, SearchScreen.SEARCH_INPUT_FALLBACK).isEmpty()) {
                    next.click();
                }
            }
        }
        return new SearchScreen(driver).waitUntilReady();
    }
}
