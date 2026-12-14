
package com.automation.driver;

import com.automation.utils.ConfigReader;
import org.openqa.selenium.WebDriver;

public final class DriverManager {

    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    private DriverManager() {
        // Prevent object creation
    }

    // Initialize browser
    public static void initDriver(String... browser) {

        if (driver.get() == null) {

            String browserName = (browser.length == 0 ||
                    browser[0] == null ||
                    browser[0].isBlank())
                    ? ConfigReader.getProperty("browser")
                    : browser[0];

            driver.set(BrowserFactory.createDriver(browserName));
        }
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
