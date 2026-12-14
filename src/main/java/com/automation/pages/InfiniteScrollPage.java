
package com.automation.pages;

import com.automation.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class InfiniteScrollPage extends BasePage {

    private static final By PARAGRAPHS = By.cssSelector(".jscroll-inner .jscroll-added");

    public InfiniteScrollPage(WebDriver driver) {
        super(driver);
    }

    public int getParagraphCount() {
        return driver.findElements(PARAGRAPHS).size();
    }

    public void scrollUntilTenNewParagraphsLoaded() {

        int initialCount = getParagraphCount();
        int requiredNewParagraphs = 10;
        int maxScrollAttempts = 20;

        Actions actions = new Actions(driver);
        int attempt = 0;

        while (getParagraphCount() - initialCount < requiredNewParagraphs
                && attempt < maxScrollAttempts) {

            int previousCount = getParagraphCount();
            attempt++;

            // Scroll using Actions
            actions.scrollByAmount(0, 700).perform();

            // Scroll using JavaScript
            ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");

            try {
                wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(PARAGRAPHS, previousCount));
                System.out.println("New content loaded. Total count: " + getParagraphCount());
            } catch (TimeoutException e) {
                System.out.println("No new content loaded in attempt: " + attempt);
            }
        }
    }

    public List<String> getLatestTenParagraphs(int initialCount) {

        List<WebElement> paragraphs = driver.findElements(PARAGRAPHS);

        wait.until(driver -> !paragraphs.get(initialCount + 9).getText().equals("Loading..."));

        return paragraphs.subList(initialCount, initialCount + 10)
                .stream()
                .map(WebElement::getText)
                .toList();
    }
}
