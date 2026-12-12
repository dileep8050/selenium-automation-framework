
package com.automation.base;

import com.automation.utils.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;

        int timeout = Integer.parseInt(
                ConfigReader.getProperty("explicit.wait")
        );

        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(timeout)
        );
    }

    // Scroll to an element
    public void scrollToElement(By locator) {

        WebElement element = wait.until(
                ExpectedConditions.presenceOfElementLocated(locator)
        );

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center', inline:'nearest'});",
                element
        );
    }

    // Click an element
    protected void click(By locator) {

        scrollToElement(locator);

        wait.until(
                ExpectedConditions.elementToBeClickable(locator)
        ).click();
    }

    // Enter text into an element
    protected void sendKeys(By locator, String value) {

        scrollToElement(locator);

        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        );

        element.clear();
        element.sendKeys(value);
    }

    // Get element text
    protected String getText(By locator) {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        ).getText();
    }

    // Get element attribute
    protected String getAttribute(By locator, String attribute) {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        ).getAttribute(attribute);
    }

    // Get current page URL
    protected String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    // Check whether element is displayed
    protected boolean isDisplayed(By locator) {

        try {
            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(locator)
            ).isDisplayed();

        } catch (TimeoutException e) {
            return false;
        }
    }

    // Get multiple elements
    protected List<WebElement> getElements(By locator) {

        return wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(locator)
        );
    }

    // Navigate to URL
    protected void navigateTo(String url) {
        driver.get(url);
    }
}
