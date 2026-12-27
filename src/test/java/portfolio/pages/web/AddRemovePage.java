package portfolio.pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public final class AddRemovePage extends BaseWebPage {
    private static final By ADD = By.xpath("//button[normalize-space()='Add Element']");
    private static final By DELETE = By.cssSelector("#elements button.added-manually");

    public AddRemovePage(WebDriver driver) { super(driver); }

    public void add() {
        int initial = count();
        click(ADD);
        wait.until(ExpectedConditions.numberOfElementsToBe(DELETE, initial + 1));
    }

    public void deleteFirst() {
        int initial = count();
        click(DELETE);
        wait.until(ExpectedConditions.numberOfElementsToBe(DELETE, initial - 1));
    }

    public int count() { return driver.findElements(DELETE).size(); }
}
