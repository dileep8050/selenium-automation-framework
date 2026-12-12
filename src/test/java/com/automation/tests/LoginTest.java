
package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.pages.LoginPage;
import com.automation.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(groups = "login")
    public void validLoginTest() {

        LoginPage loginPage = new LoginPage(getDriver());

        // Open Login Page
        getDriver().get(ConfigReader.getProperty("login.url"));

        // Enter Valid Credentials
        loginPage.enterUsername("tomsmith");
        loginPage.enterPassword("SuperSecretPassword!");
        loginPage.clickLogin();

        // Verify Successful Login
        Assert.assertTrue(
                loginPage.getLoginMessage().contains("You logged into a secure area!"),
                "Login was unsuccessful"
        );

        // Logout
        loginPage.clickLogout();

        // Verify Logout
        Assert.assertTrue(
                loginPage.getLoginMessage().contains("You logged out of the secure area!"),
                "Logout was unsuccessful"
        );
    }

    @Test(groups = "login")
    public void invalidLoginTest() {

        LoginPage loginPage = new LoginPage(getDriver());

        // Open Login Page
        getDriver().get(ConfigReader.getProperty("login.url"));

        // Enter Invalid Credentials
        loginPage.enterUsername("invalidUser");
        loginPage.enterPassword("invalidPassword");
        loginPage.clickLogin();

        // Verify Error Message
        Assert.assertTrue(
                loginPage.getLoginMessage().contains("Your username is invalid!"),
                "Invalid login error message was not displayed"
        );
    }
}
