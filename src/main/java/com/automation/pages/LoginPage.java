
package com.automation.pages;

import com.automation.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    // Locators
    private final By username = By.id("username");
    private final By password = By.id("password");
    private final By loginButton = By.cssSelector("button[type='submit']");
    private final By flashMessage = By.id("flash");
    private final By logoutButton = By.cssSelector("a[href='/logout']");

    // Constructor
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // Enter Username
    public void enterUsername(String userName) {
        sendKeys(username, userName);
    }

    // Enter Password
    public void enterPassword(String passWord) {
        sendKeys(password, passWord);
    }

    // Click Login
    public void clickLogin() {
        click(loginButton);
    }

    // Get Login Message
    public String getLoginMessage() {
        return getText(flashMessage);
    }

    // Logout
    public void clickLogout() {
        click(logoutButton);
    }
}
