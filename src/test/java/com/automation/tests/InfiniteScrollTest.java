package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.pages.InfiniteScrollPage;
import com.automation.utils.ConfigReader;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class InfiniteScrollTest extends BaseTest {

    @Test(groups = "scroll")
    public void verifyInfiniteScroll() {

        getDriver().get(
                ConfigReader.getProperty("infinite-scroll.url")
        );

        InfiniteScrollPage page = new InfiniteScrollPage(getDriver());

        WebDriverWait wait =
                new WebDriverWait(getDriver(), Duration.ofSeconds(15));

        int initialCount = page.getParagraphs().size();
        int expectedCount = initialCount + 10;

        System.out.println("Initial count: " + initialCount);

        // First scroll using Selenium Actions
        page.scrollUsingActions();

        // Continue scrolling until 10 new paragraphs load
        while (page.getParagraphs().size() < expectedCount) {

            int previousCount = page.getParagraphs().size();

            page.scrollUsingJavaScript();

            wait.until(driver ->
                    page.getParagraphs().size() > previousCount
            );

            System.out.println(
                    "Current count: " + page.getParagraphs().size()
            );
        }

        List<WebElement> paragraphs = page.getParagraphs();

        Assert.assertTrue(paragraphs.size() >= expectedCount);

        System.out.println("\n========== Latest 10 Paragraphs ==========");

        for (int i = initialCount; i < expectedCount; i++) {
            System.out.println(paragraphs.get(i).getText());
        }
    }
}