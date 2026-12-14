
package com.automation.pages;

import com.automation.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ShadowDOMPage extends BasePage {

    public ShadowDOMPage(WebDriver driver) {
        super(driver);
    }

    public void clickShopButton() {

        WebElement root = driver.findElement(By.tagName("shop-app"));
        SearchContext shadowRoot1 = root.getShadowRoot();
        WebElement ironPages = shadowRoot1.findElement(By.cssSelector("iron-pages"));
        WebElement shopHome = ironPages.findElement(By.cssSelector("shop-home[name='home']"));
        SearchContext shadowRoot2 = shopHome.getShadowRoot();
        shadowRoot2.findElement(By.cssSelector("div:nth-child(2) > shop-button > a")).click();

    }
}
