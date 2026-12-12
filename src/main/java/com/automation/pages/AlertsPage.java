
package com.automation.pages;

import com.automation.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AlertsPage extends BasePage {

    private final By alertButton =
            By.id("alertButton");

    private final By timerAlertButton =
            By.id("timerAlertButton");

    private final By confirmButton =
            By.id("confirmButton");

    private final By promptButton =
            By.id("promtButton");

    private final By confirmResult =
            By.id("confirmResult");

    private final By promptResult =
            By.id("promptResult");

    public AlertsPage(WebDriver driver) {
        super(driver);
    }

    // Click the first alert button
    public void clickAlertButton() {
        click(alertButton);
    }

    // Click the timer alert button
    public void clickTimerAlertButton() {
        click(timerAlertButton);
    }

    // Click the confirmation button
    public void clickConfirmButton() {
        click(confirmButton);
    }

    // Click the prompt button
    public void clickPromptButton() {
        click(promptButton);
    }

    // Wait for JavaScript alert
    public String getAlertMessage() {

        wait.until(ExpectedConditions.alertIsPresent());

        return driver.switchTo().alert().getText();
    }

    // Accept JavaScript alert
    public void acceptAlert() {
        driver.switchTo().alert().accept();
    }

    // Dismiss JavaScript alert
    public void dismissAlert() {
        driver.switchTo().alert().dismiss();
    }

    // Enter text into prompt alert
    public void enterPromptText(String text) {
        driver.switchTo().alert().sendKeys(text);
    }

    // Get confirmation result
    public String getConfirmResult() {
        return getText(confirmResult);
    }

    // Get prompt result
    public String getPromptResult() {
        return getText(promptResult);
    }
}
