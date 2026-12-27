package portfolio.tests.web;

import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;
import portfolio.drivers.WebDriverFactory;
import portfolio.pages.web.*;
import portfolio.utils.FailureArtifacts;

import static org.testng.Assert.*;

public class InternetTests {
    private WebDriver driver;
    private HomePage home;

    @BeforeMethod
    public void setUp() {
        driver = WebDriverFactory.create();
        home = new HomePage(driver).open();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        if (driver != null) {
            try { FailureArtifacts.capture(driver, result); }
            finally {
                try { driver.quit(); }
                finally { driver = null; }
            }
        }
    }

    @Test(description = "WEB-01: home page and navigation")
    public void homeAndNavigation() {
        assertEquals(home.welcomeHeading(), "Welcome to the-internet");
        home.navigateTo("Checkboxes");
        CheckboxesPage page = new CheckboxesPage(driver);
        assertEquals(page.heading(), "Checkboxes");
        assertTrue(page.currentUrl().endsWith("/checkboxes"), "Wrong section URL");
    }

    @Test(description = "WEB-02: check and uncheck checkboxes")
    public void changeCheckboxes() {
        home.navigateTo("Checkboxes");
        CheckboxesPage page = new CheckboxesPage(driver);
        assertFalse(page.selected(0), "First checkbox should initially be unchecked");
        assertTrue(page.selected(1), "Second checkbox should initially be checked");
        page.setSelected(0, true);
        page.setSelected(1, false);
        assertTrue(page.selected(0));
        assertFalse(page.selected(1));
    }

    @DataProvider(name = "dropdownOptions")
    public Object[][] dropdownOptions() {
        return new Object[][] { {"Option 1"}, {"Option 2"} };
    }

    @Test(dataProvider = "dropdownOptions", description = "WEB-03: choose dropdown option")
    public void selectDropdownOption(String option) {
        home.navigateTo("Dropdown");
        DropdownPage page = new DropdownPage(driver);
        page.selectOption(option);
        assertEquals(page.selectedOption(), option);
    }

    @DataProvider(name = "numbers")
    public Object[][] numbers() {
        return new Object[][] { {"42"}, {"-17"}, {"0"} };
    }

    @Test(dataProvider = "numbers", description = "WEB-04: input valid number")
    public void inputNumber(String number) {
        home.navigateTo("Inputs");
        InputsPage page = new InputsPage(driver);
        page.enterNumber(number);
        assertEquals(page.value(), number);
    }

    @Test(description = "WEB-05: add and delete elements")
    public void addAndDeleteElement() {
        home.navigateTo("Add/Remove Elements");
        AddRemovePage page = new AddRemovePage(driver);
        assertEquals(page.count(), 0);
        page.add();
        page.add();
        assertEquals(page.count(), 2);
        page.deleteFirst();
        assertEquals(page.count(), 1);
        page.deleteFirst();
        assertEquals(page.count(), 0);
    }

    @Test(description = "WEB-06: explicit wait for asynchronous content")
    public void waitForDynamicContent() {
        home.navigateTo("Dynamic Loading");
        DynamicLoadingPage page = new DynamicLoadingPage(driver);
        page.openExampleTwo();
        assertFalse(page.resultVisible(), "Result should be hidden before clicking Start");
        page.start();
        assertEquals(page.waitForResult(), "Hello World!");
    }
}
