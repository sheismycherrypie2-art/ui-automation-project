package portfolio.pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.List;

public final class CheckboxesPage extends BaseWebPage {
    private static final By CHECKBOXES = By.cssSelector("#checkboxes input[type='checkbox']");

    public CheckboxesPage(WebDriver driver) { super(driver); }

    private WebElement checkbox(int index) {
        List<WebElement> boxes = wait.until(ExpectedConditions.numberOfElementsToBe(CHECKBOXES, 2));
        return boxes.get(index);
    }

    public boolean selected(int index) { return checkbox(index).isSelected(); }

    public void setSelected(int index, boolean expected) {
        WebElement element = checkbox(index);
        if (element.isSelected() != expected) {
            wait.until(ExpectedConditions.elementToBeClickable(element)).click();
        }
        wait.until(d -> checkbox(index).isSelected() == expected);
    }
}
