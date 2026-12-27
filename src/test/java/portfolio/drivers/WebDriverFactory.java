package portfolio.drivers;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.GeckoDriverService;
import portfolio.config.TestConfig;
import java.io.File;
import java.time.Duration;
import java.util.Locale;

public final class WebDriverFactory {
    private WebDriverFactory() { }

    public static WebDriver create() {
        String browser = TestConfig.required("web.browser").toLowerCase(Locale.ROOT);
        String binary = TestConfig.get("web.browserBinary");
        String driverPath = TestConfig.get("web.driverPath");
        boolean headless = TestConfig.flag("web.headless");
        WebDriver driver;
        switch (browser) {
            case "chrome" -> {
                ChromeOptions options = new ChromeOptions();
                if (headless) options.addArguments("--headless=new");
                if (!binary.isBlank()) options.setBinary(binary);
                ChromeDriverService.Builder service = new ChromeDriverService.Builder();
                if (!driverPath.isBlank()) service.usingDriverExecutable(new File(driverPath));
                driver = new ChromeDriver(service.build(), options);
            }
            case "firefox" -> {
                FirefoxOptions options = new FirefoxOptions();
                if (headless) options.addArguments("-headless");
                if (!binary.isBlank()) options.setBinary(binary);
                GeckoDriverService.Builder service = new GeckoDriverService.Builder();
                if (!driverPath.isBlank()) service.usingDriverExecutable(new File(driverPath));
                driver = new FirefoxDriver(service.build(), options);
            }
            default -> throw new IllegalArgumentException("Supported browsers: chrome, firefox");
        }
        try {
            driver.manage().timeouts().implicitlyWait(Duration.ZERO);
            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
            driver.manage().window().setSize(new Dimension(1366, 900));
            return driver;
        } catch (RuntimeException e) {
            driver.quit();
            throw e;
        }
    }
}
