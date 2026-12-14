package com.automation.pages;

import com.automation.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.util.List;

public class InfiniteScrollPage extends BasePage {

    private final By paragraphs = By.cssSelector(".jscroll-added");

    public InfiniteScrollPage(WebDriver driver) {
        super(driver);
    }

    // Scroll using Selenium Actions
    public void scrollUsingActions() {
        new Actions(driver)
                .scrollByAmount(0, 700)
                .perform();
    }

    // Scroll using JavaScript
    public void scrollUsingJavaScript() {
        ((JavascriptExecutor) driver).executeScript(
                "window.scrollTo(0, 0);" +
                        "window.scrollTo(0, document.body.scrollHeight);"
        );
    }

    // Get dynamically loaded paragraphs
    public List<WebElement> getParagraphs() {
        return driver.findElements(paragraphs);
    }
}