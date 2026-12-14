
package com.automation.tests;

import com.automation.driver.BrowserFactory;
import com.automation.pages.LoginPage;
import com.automation.utils.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ParallelBrowserTest {

    @DataProvider(name = "browsers", parallel = true)
    public Object[][] getBrowsers() {
        return new Object[][] {
                {"chrome"},
                {"firefox"},
                {"edge"}
        };
    }

    @Test(dataProvider = "browsers", groups = "parallel")
    public void verifyLoginInMultipleBrowsers(String browser) {

        WebDriver driver = BrowserFactory.createDriver(browser);

        try {
            driver.manage().window().maximize();
            driver.get(ConfigReader.getProperty("parallel-login.url"));
            LoginPage loginPage = new LoginPage(driver);

            loginPage.enterUsername("tomsmith");
            loginPage.enterPassword("SuperSecretPassword!");
            loginPage.clickLogin();

            String message = loginPage.getLoginMessage();

            Assert.assertTrue(
                    message.contains("You logged into a secure area!"),
                    "Login failed in browser: " + browser
            );

            System.out.println(
                    "Login successful in: " + browser);

        } finally {
            driver.quit();
        }
    }
}
