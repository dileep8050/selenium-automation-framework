
package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.pages.SelectMenuPage;
import com.automation.utils.ConfigReader;
import org.testng.annotations.Test;

public class SelectMenuTest extends BaseTest {

    @Test(groups = "dropdown")
    public void dropdownSelectionTest() {

        SelectMenuPage selectMenuPage = new SelectMenuPage(getDriver());

        // Open Select Menu Page
        getDriver().get(ConfigReader.getProperty("dropdown.url"));

        // 1. Select Value
        selectMenuPage.selectValueOption("Group 1, option 1");

        // 2. Select One
        selectMenuPage.selectOneOption("Other");

        // 3. Old Style Select
        selectMenuPage.selectOldStyleOption("Blue");

        // 4. Custom Multi Select
        selectMenuPage.selectMultiSelectOption("Green");
        selectMenuPage.selectMultiSelectOption("Blue");

        // 5. Standard Multi Select
        selectMenuPage.selectStandardMultiOptions("Volvo", "Saab");
    }
}
