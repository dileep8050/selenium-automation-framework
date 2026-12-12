
package com.automation.driver;

import com.automation.utils.ConfigReader;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.io.File;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

public final class BrowserFactory {

    private BrowserFactory() {
        // Prevent object creation
    }

    public static WebDriver createDriver(String browser) {

        String downloadPath = Paths.get(
                System.getProperty("user.dir"),
                ConfigReader.getProperty("download.directory")
        ).toString();

        // Create download directory if it doesn't exist
        File downloadFolder = new File(downloadPath);

        if (!downloadFolder.exists()) {
            downloadFolder.mkdirs();
        }

        switch (browser.toLowerCase()) {

            case "chrome":

                ChromeOptions chromeOptions = new ChromeOptions();

                Map<String, Object> chromePrefs = new HashMap<>();
                chromePrefs.put("download.default_directory", downloadPath);
                chromePrefs.put("download.prompt_for_download", false);
                chromePrefs.put("download.directory_upgrade", true);
                chromePrefs.put("safebrowsing.enabled", true);

                chromeOptions.setExperimentalOption("prefs", chromePrefs);

                return new ChromeDriver(chromeOptions);

            case "firefox":

                FirefoxOptions firefoxOptions = new FirefoxOptions();

                firefoxOptions.addPreference("browser.download.folderList", 2);
                firefoxOptions.addPreference("browser.download.dir", downloadPath);
                firefoxOptions.addPreference("browser.download.useDownloadDir", true);
                firefoxOptions.addPreference("browser.helperApps.neverAsk.saveToDisk", "application/octet-stream,application/pdf");
                firefoxOptions.addPreference("pdfjs.disabled", true);
                return new FirefoxDriver(firefoxOptions);

            case "edge":

                EdgeOptions edgeOptions = new EdgeOptions();

                Map<String, Object> edgePrefs = new HashMap<>();
                edgePrefs.put("download.default_directory", downloadPath);
                edgePrefs.put("download.prompt_for_download", false);
                edgePrefs.put("download.directory_upgrade", true);
                edgePrefs.put("safebrowsing.enabled", true);

                edgeOptions.setExperimentalOption("prefs", edgePrefs);

                return new EdgeDriver(edgeOptions);

            default:

                throw new IllegalArgumentException(
                        "Unsupported browser: " + browser
                );
        }
    }
}
