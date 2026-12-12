
package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.pages.AmazonPage;
import com.automation.utils.ConfigReader;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AmazonTest extends BaseTest {

    @Test(groups = "amazon")
    public void searchAndVerifyProductTest() {

        AmazonPage amazonPage = new AmazonPage(getDriver());

        // Open Amazon
        getDriver().get(ConfigReader.getProperty("amazon.url"));

        // Search product
        String searchProduct = "Selenium WebDriver";
        amazonPage.searchProduct(searchProduct);

        // Click matching product
        amazonPage.clickProductByName(searchProduct);

        // Get product details
        String productTitle = amazonPage.getProductTitle();
        String productUrl = amazonPage.getProductUrl();

        System.out.println("Product Title: " + productTitle);
        System.out.println("Product URL: " + productUrl);

        // Verify product title
        Assert.assertTrue(
                productTitle.toLowerCase().contains(searchProduct.toLowerCase()),
                "Product title does not contain search keyword"
        );

        // Verify product URL
        Assert.assertTrue(
                productUrl.contains("amazon.in"),
                "Product URL is not from Amazon India"
        );
    }
}
