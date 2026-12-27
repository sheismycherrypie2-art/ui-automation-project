package portfolio.pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import portfolio.config.TestConfig;

import java.util.Optional;

public abstract class BaseMobileScreen {
    protected final AndroidDriver driver;
    protected final WebDriverWait wait;

    protected BaseMobileScreen(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, TestConfig.seconds("mobile.waitSeconds"));
    }

    protected static By id(String suffix) {
        return By.id(TestConfig.required("mobile.appPackage") + ":id/" + suffix);
    }

    protected Optional<WebElement> visibleNow(By... locators) {
        for (By locator : locators) {
            for (WebElement element : driver.findElements(locator)) {
                try {
                    if (element.isDisplayed()) return Optional.of(element);
                } catch (StaleElementReferenceException ignored) {
                    // Android may update its accessibility tree while results load.
                }
            }
        }
        return Optional.empty();
    }

    protected WebElement visible(By... locators) {
        return wait.withMessage("No visible mobile element for " + java.util.Arrays.toString(locators))
            .until(d -> visibleNow(locators).orElse(null));
    }

    protected static String xpathLiteral(String value) {
        if (!value.contains("'")) return "'" + value + "'";
        if (!value.contains("\"")) return "\"" + value + "\"";
        return "concat('" + value.replace("'", "',\"'\",'") + "')";
    }
}
