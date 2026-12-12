
package com.automation.driver;

import com.automation.utils.ConfigReader;
import org.openqa.selenium.WebDriver;

public final class DriverManager {

    private static final ThreadLocal<WebDriver> driver =            new ThreadLocal<>();

    private DriverManager() {
        // Prevent object creation
    }

    // Initialize browser
    public static void initDriver() {

        String browser = ConfigReader.getProperty("browser");

        driver.set(BrowserFactory.createDriver(browser));
    }

    // Get browser instance
    public static WebDriver getDriver() {
        return driver.get();
    }

    // Close browser
    public static void quitDriver() {

        if (driver.get() != null) {

            try {
                driver.get().quit();

            } finally {
                driver.remove();
            }
        }
    }
}
