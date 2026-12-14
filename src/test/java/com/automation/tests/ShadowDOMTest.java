package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.pages.ShadowDOMPage;
import com.automation.utils.ConfigReader;
import org.testng.annotations.Test;

public class ShadowDOMTest extends BaseTest {

    @Test(groups = "shadow")
    public void verifyShadowDOMNavigation() {

        getDriver().get(ConfigReader.getProperty("shadow-dom.url"));

        ShadowDOMPage shadowDOMPage = new ShadowDOMPage(getDriver());
        shadowDOMPage.clickShopButton();
    }
}