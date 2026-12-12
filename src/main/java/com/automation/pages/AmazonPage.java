
package com.automation.pages;

import com.automation.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;
import java.util.Set;

public class AmazonPage extends BasePage {

    private final By searchBox =
            By.id("twotabsearchtextbox");

    private final By searchButton =
            By.id("nav-search-submit-button");

    private final By productResults =
            By.xpath("//div[@data-component-type='s-search-result']");

    private final By productTitle =
            By.id("productTitle");

    public AmazonPage(WebDriver driver) {
        super(driver);
    }

    // Search for a product
    public void searchProduct(String productName) {

        sendKeys(searchBox, productName);
        click(searchButton);
    }

    // Find and click a matching product
    public void clickProductByName(String productName) {

        List<WebElement> products = getElements(productResults);

        String originalWindow = driver.getWindowHandle();

        for (WebElement product : products) {

            List<WebElement> headings = product.findElements(By.cssSelector("h2"));

            if (headings.isEmpty()) {
                continue;
            }

            String title = headings.get(0).getText();

            if (title.toLowerCase().contains(productName.toLowerCase())) {
                WebElement link = headings.get(0).findElement(By.xpath("./ancestor::a[1]"));
                System.out.println("Selected Product: " + title);
                link.click();

                // Wait until the new tab opens
                wait.until(ExpectedConditions.numberOfWindowsToBe(2));

                // Switch to the newly opened tab
                Set<String> windows = driver.getWindowHandles();

                for (String window : windows) {
                    if (!window.equals(originalWindow)) {
                        driver.switchTo().window(window);
                        break;
                    }
                }

                // Wait for product title
                wait.until(ExpectedConditions.visibilityOfElementLocated(productTitle));

                System.out.println("Current URL: " + driver.getCurrentUrl());
                System.out.println("Page Title: " + driver.getTitle());

                return;
            }
        }

        throw new NoSuchElementException("Product not found: " + productName);
    }

    // Get product title
    public String getProductTitle() {
        return getText(productTitle);
    }

    // Get product URL
    public String getProductUrl() {
        return getCurrentUrl();
    }
}
