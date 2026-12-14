
package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.pages.InfiniteScrollPage;
import com.automation.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class InfiniteScrollTest extends BaseTest {

    @Test(groups = "scroll")
    public void verifyInfiniteScrollLoadsTenNewParagraphs() {

        getDriver().get(ConfigReader.getProperty("infinite-scroll.url"));
        InfiniteScrollPage infiniteScrollPage = new InfiniteScrollPage(getDriver());

        int initialCount = infiniteScrollPage.getParagraphCount();

        System.out.println("Initial Paragraph Count: " + initialCount);

        infiniteScrollPage.scrollUntilTenNewParagraphsLoaded();

        int finalCount = infiniteScrollPage.getParagraphCount();

        System.out.println("Final Paragraph Count: " + finalCount);

        Assert.assertEquals(
                finalCount - initialCount,
                10,
                "Expected 10 additional paragraphs to load"
        );

        List<String> latestParagraphs = infiniteScrollPage.getLatestTenParagraphs(initialCount);

        System.out.println("\n========== LATEST 10 PARAGRAPHS ==========");

        for (int i = 0; i < latestParagraphs.size(); i++) {

            System.out.println("\n================================");
            System.out.println("Paragraph " + (i + 1));
            System.out.println("================================");

            System.out.println(latestParagraphs.get(i));
        }

        System.out.println("\n========== END OF PARAGRAPHS ==========");

        Assert.assertEquals(
                latestParagraphs.size(),
                10,
                "Expected to retrieve the latest 10 paragraphs"
        );
    }
}
