package portfolio.pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import portfolio.config.TestConfig;

public final class HomePage extends BaseWebPage {
    private static final By WELCOME = By.cssSelector("h1.heading");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public HomePage open() {
        driver.get(TestConfig.required("web.baseUrl"));
        visible(WELCOME);
        return this;
    }

    public String welcomeHeading() {
        return visible(WELCOME).getText();
    }

    public void navigateTo(String linkText) {
        click(By.linkText(linkText));
    }
}
