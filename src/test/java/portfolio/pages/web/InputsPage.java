package portfolio.pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public final class InputsPage extends BaseWebPage {
    private static final By NUMBER_FIELD = By.cssSelector("input[type='number']");

    public InputsPage(WebDriver driver) { super(driver); }

    public void enterNumber(String number) {
        WebElement field = visible(NUMBER_FIELD);
        field.clear();
        field.sendKeys(number);
        wait.until(ExpectedConditions.attributeToBe(NUMBER_FIELD, "value", number));
    }

    public String value() { return visible(NUMBER_FIELD).getDomProperty("value"); }
}
