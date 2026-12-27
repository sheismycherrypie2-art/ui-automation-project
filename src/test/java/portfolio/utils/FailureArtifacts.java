package portfolio.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

public final class FailureArtifacts {
    private FailureArtifacts() { }

    public static void capture(WebDriver driver, ITestResult result) {
        if (driver == null || result.isSuccess()) return;
        String prefix = result.getTestClass().getRealClass().getSimpleName() + "-"
            + result.getMethod().getMethodName() + "-" + UUID.randomUUID().toString().substring(0, 8);
        Path dir = Path.of("target", "failure-artifacts");
        try {
            Files.createDirectories(dir);
        } catch (Exception e) {
            System.err.println("Cannot create diagnostics directory: " + e);
            return;
        }
        try {
            if (driver instanceof TakesScreenshot) {
                byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                Files.write(dir.resolve(prefix + ".png"), screenshot);
            }
        } catch (Exception e) {
            System.err.println("Cannot save screenshot: " + e);
        }
        try {
            Files.writeString(dir.resolve(prefix + ".txt"), driver.getPageSource(), StandardCharsets.UTF_8);
        } catch (Exception e) {
            System.err.println("Cannot save page source: " + e);
        }
    }
}
