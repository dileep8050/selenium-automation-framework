
package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.pages.PracticeFormPage;
import com.automation.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PracticeFormTest extends BaseTest {

    @Test(groups = "form")
    public void studentRegistrationFormTest() {

        PracticeFormPage formPage = new PracticeFormPage(getDriver());

        // Open Registration Form
        getDriver().get(ConfigReader.getProperty("form.url"));

        // Enter Student Details
        formPage.enterFirstName("John");
        formPage.enterLastName("Smith");
        formPage.enterEmail("john.smith@example.com");
        formPage.enterMobile("9876543210");

        // Select Gender
        formPage.selectMaleGender();

        // Select Date of Birth
        formPage.selectDateOfBirth("15 Dec 2000");

        Assert.assertEquals(
                formPage.getDateOfBirth(),
                "15 Dec 2000",
                "Date of Birth was not updated"
        );

        // Select Subject
        formPage.selectSubject("Maths");

        // Select Hobby
        formPage.selectReadingHobby();

        // Enter Address
        formPage.enterAddress("Bangalore, Karnataka");

        // Select State and City
        formPage.selectState("NCR");
        formPage.selectCity("Delhi");

        // Submit Form
        formPage.submitForm();

        // Verify Submission
        Assert.assertEquals(
                formPage.getResultHeading(),
                "Thanks for submitting the form",
                "Registration form submission failed"
        );
    }
}
