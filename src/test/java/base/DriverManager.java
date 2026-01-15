package base;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import utils.ConfigReader;

import java.net.URL;
import java.time.Duration;

public class DriverManager {

    private static final ThreadLocal<AndroidDriver> driver = new ThreadLocal<>();

    public static void initDriver() {
        try {
            UiAutomator2Options options = new UiAutomator2Options();

            // ===== Mandatory =====
            options.setPlatformName(ConfigReader.get("platformName"));
            options.setAutomationName(ConfigReader.get("automationName"));
            options.setDeviceName(ConfigReader.get("deviceName"));

            // ===== App Launch (NATURAL) =====
            options.setAppPackage(ConfigReader.get("appPackage"));
            options.setCapability("autoLaunch", true);
            options.setCapability("appWaitActivity", "*");


            // ===== Stability =====
            options.setNoReset(Boolean.parseBoolean(ConfigReader.get("noReset")));

            options.setNewCommandTimeout(
                    Duration.ofSeconds(
                            Long.parseLong(ConfigReader.get("newCommandTimeout"))
                    )
            );

            options.setUiautomator2ServerLaunchTimeout(
                    Duration.ofMillis(
                            Long.parseLong(ConfigReader.get("uiautomator2ServerLaunchTimeout"))
                    )
            );

            options.setAutoGrantPermissions(
                    Boolean.parseBoolean(ConfigReader.get("autoGrantPermissions"))
            );

            // ===== Appium Server =====
            URL serverUrl = new URL(ConfigReader.get("appiumServerUrl"));
            driver.set(new AndroidDriver(serverUrl, options));

        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize Android driver", e);
        }
    }

    public static AndroidDriver getDriver() {
        return driver.get();
    }

    public static void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}
