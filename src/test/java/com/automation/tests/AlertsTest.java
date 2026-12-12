
package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.pages.AlertsPage;
import com.automation.utils.ConfigReader;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AlertsTest extends BaseTest {

    // Scenario 1: Simple Alert
    @Test(groups = "alerts")
    public void verifySimpleAlertTest() {

        AlertsPage alertsPage = new AlertsPage(getDriver());
        getDriver().get(ConfigReader.getProperty("alerts.url"));
        alertsPage.clickAlertButton();
        String alertMessage = alertsPage.getAlertMessage();
        System.out.println("Alert Message: " + alertMessage);
        Assert.assertEquals(alertMessage, "You clicked a button");
        alertsPage.acceptAlert();
    }

    // Scenario 2: Timer Alert
    @Test(groups = "alerts")
    public void verifyTimerAlertTest() {

        AlertsPage alertsPage = new AlertsPage(getDriver());
        getDriver().get(ConfigReader.getProperty("alerts.url"));
        alertsPage.clickTimerAlertButton();
        String alertMessage = alertsPage.getAlertMessage();
        System.out.println("Timer Alert Message: " + alertMessage);
        Assert.assertEquals(alertMessage, "This alert appeared after 5 seconds");
        alertsPage.acceptAlert();
    }

    // Scenario 3: Confirmation Alert - Cancel
    @Test(groups = "alerts")
    public void verifyConfirmationAlertTest() {

        AlertsPage alertsPage = new AlertsPage(getDriver());
        getDriver().get(ConfigReader.getProperty("alerts.url"));
        alertsPage.clickConfirmButton();
        String alertMessage = alertsPage.getAlertMessage();
        System.out.println("Confirmation Alert: " + alertMessage);
        Assert.assertEquals(alertMessage, "Do you confirm action?");
        alertsPage.dismissAlert();
        Assert.assertTrue(
                alertsPage.getConfirmResult().contains("Cancel"),
                "Confirmation Cancel result is incorrect"
        );
    }

    // Scenario 4: Prompt Alert - Enter Text
    @Test(groups = "alerts")
    public void verifyPromptAlertTest() {

        AlertsPage alertsPage = new AlertsPage(getDriver());
        getDriver().get(ConfigReader.getProperty("alerts.url"));
        String inputText = "Selenium Automation";
        alertsPage.clickPromptButton();
        String alertMessage = alertsPage.getAlertMessage();
        System.out.println("Prompt Alert: " + alertMessage);
        Assert.assertEquals(alertMessage, "Please enter your name");
        alertsPage.enterPromptText(inputText);
        alertsPage.acceptAlert();
        Assert.assertTrue(
                alertsPage.getPromptResult().contains(inputText),
                "Prompt result does not contain entered text"
        );
    }
}
