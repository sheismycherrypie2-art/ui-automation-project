package portfolio.pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.ExpectedConditions;

public final class DropdownPage extends BaseWebPage {
    private static final By DROPDOWN = By.id("dropdown");

    public DropdownPage(WebDriver driver) { super(driver); }

    public void selectOption(String value) {
        new Select(wait.until(ExpectedConditions.elementToBeClickable(DROPDOWN))).selectByVisibleText(value);
        wait.until(d -> value.equals(selectedOption()));
    }

    public String selectedOption() {
        return new Select(visible(DROPDOWN)).getFirstSelectedOption().getText();
    }
}
