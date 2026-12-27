package portfolio.pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public final class DynamicLoadingPage extends BaseWebPage {
    private static final By EXAMPLE_2 = By.partialLinkText("Example 2");
    private static final By START = By.cssSelector("#start button");
    private static final By RESULT = By.cssSelector("#finish h4");

    public DynamicLoadingPage(WebDriver driver) { super(driver); }

    public void openExampleTwo() {
        click(EXAMPLE_2);
        visible(START);
    }

    public boolean resultVisible() {
        return driver.findElements(RESULT).stream().anyMatch(e -> e.isDisplayed());
    }

    public void start() { click(START); }

    public String waitForResult() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(RESULT)).getText();
    }
}
