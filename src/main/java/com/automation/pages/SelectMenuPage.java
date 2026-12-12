
package com.automation.pages;

import com.automation.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectMenuPage extends BasePage {

    // Locators

    // 1. Custom Select Value Dropdown
    private final By selectValue = By.id("withOptGroup");

    // 2. Custom Select One Dropdown
    private final By selectOne = By.id("selectOne");

    // 3. HTML Old Style Dropdown
    private final By oldStyleSelect = By.id("oldSelectMenu");

    // 4. Custom Multi Select Dropdown
    private final By multiSelectInput = By.id("react-select-4-input");

    // 5. HTML Standard Multi Select
    private final By standardMultiSelect = By.id("cars");

    // Constructor
    public SelectMenuPage(WebDriver driver) {
        super(driver);
    }

    // Select Value Dropdown
    public void selectValueOption(String value) {

        click(selectValue);

        click(By.xpath(
                "//div[@id='withOptGroup']//div[contains(@class,'option') and text()='"
                        + value + "']"
        ));
    }

    // Select One Dropdown
    public void selectOneOption(String value) {
        click(selectOne);
        click(By.xpath("//div[@id='selectOne']//div[contains(@class,'option') and text()='" + value + "']"));
    }

    // Select Old Style HTML Dropdown
    public void selectOldStyleOption(String value) {
        Select dropdown = new Select(driver.findElement(oldStyleSelect));
        dropdown.selectByVisibleText(value);
    }

    // Select Custom Multi Select Option
    public void selectMultiSelectOption(String value) {
        sendKeys(multiSelectInput, value);
        click(By.xpath("//div[contains(@id,'react-select-4-option') and text()='"
                + value + "']"
        ));
    }

    // Select Standard HTML Multi Select Options
    public void selectStandardMultiOptions(String... values) {

        Select dropdown = new Select(driver.findElement(standardMultiSelect));

        for (String value : values) {
            dropdown.selectByVisibleText(value);
        }
    }
}
