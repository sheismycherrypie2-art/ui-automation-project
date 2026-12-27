package portfolio.drivers;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import portfolio.config.TestConfig;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;

public final class AndroidDriverFactory {
    private AndroidDriverFactory() { }

    public static AndroidDriver create() throws Exception {
        UiAutomator2Options options = new UiAutomator2Options()
            .setDeviceName(TestConfig.required("mobile.deviceName"))
            .setAppPackage(TestConfig.required("mobile.appPackage"))
            .setAppActivity(TestConfig.required("mobile.appActivity"))
            .setAppWaitActivity("*")
            .setNoReset(true)
            .setAutoGrantPermissions(true)
            .setNewCommandTimeout(Duration.ofSeconds(120));

        // noReset avoids repeating onboarding and changing a user's app data.
        // On a dedicated test emulator, terminate the app when the session ends.
        options.setCapability("appium:forceAppLaunch", true);
        options.setCapability("appium:shouldTerminateApp", true);

        String udid = TestConfig.get("mobile.udid");
        if (!udid.isBlank()) options.setUdid(udid);

        String apk = TestConfig.get("mobile.appPath");
        if (!apk.isBlank()) {
            Path path = Path.of(apk).toAbsolutePath().normalize();
            if (!Files.isRegularFile(path)) throw new IllegalArgumentException("APK not found: " + path);
            options.setApp(path.toString());
        }

        AndroidDriver driver = new AndroidDriver(
            URI.create(TestConfig.required("mobile.serverUrl")).toURL(), options);
        try {
            driver.manage().timeouts().implicitlyWait(Duration.ZERO);
            return driver;
        } catch (RuntimeException e) {
            driver.quit();
            throw e;
        }
    }
}
