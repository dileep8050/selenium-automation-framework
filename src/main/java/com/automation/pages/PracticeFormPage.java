
package com.automation.pages;

import com.automation.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class PracticeFormPage extends BasePage {

    // Locators
    private final By firstName = By.id("firstName");
    private final By lastName = By.id("lastName");
    private final By email = By.id("userEmail");
    private final By mobile = By.id("userNumber");

    private final By genderMale =
            By.cssSelector("label[for='gender-radio-1']");

    private final By dateOfBirth = By.id("dateOfBirthInput");

    private final By monthDropdown =
            By.className("react-datepicker__month-select");

    private final By yearDropdown =
            By.className("react-datepicker__year-select");

    private final By subjects = By.id("subjectsInput");

    private final By readingHobby =
            By.cssSelector("label[for='hobbies-checkbox-2']");

    private final By address = By.id("currentAddress");

    private final By stateInput =
            By.id("react-select-3-input");

    private final By cityInput =
            By.id("react-select-4-input");

    private final By submitButton = By.id("submit");

    private final By resultHeading =
            By.id("example-modal-sizes-title-lg");


    // Constructor
    public PracticeFormPage(WebDriver driver) {
        super(driver);
    }


    // First Name
    public void enterFirstName(String value) {
        sendKeys(firstName, value);
    }


    // Last Name
    public void enterLastName(String value) {
        sendKeys(lastName, value);
    }


    // Email
    public void enterEmail(String value) {
        sendKeys(email, value);
    }


    // Mobile
    public void enterMobile(String value) {
        sendKeys(mobile, value);
    }


    // Gender
    public void selectMaleGender() {
        click(genderMale);
    }


    // Date of Birth
    public void selectDateOfBirth(String date) {

        LocalDate dob = LocalDate.parse(
                date,
                DateTimeFormatter.ofPattern(
                        "dd MMM yyyy", Locale.ENGLISH
                )
        );

        click(dateOfBirth);

        scrollToElement(monthDropdown);

        Select monthSelect = new Select(
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                monthDropdown
                        )
                )
        );

        monthSelect.selectByValue(
                String.valueOf(dob.getMonthValue() - 1)
        );

        Select yearSelect = new Select(
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                yearDropdown
                        )
                )
        );

        yearSelect.selectByVisibleText(
                String.valueOf(dob.getYear())
        );

        By day = By.cssSelector(
                ".react-datepicker__day--"
                        + String.format("%03d", dob.getDayOfMonth())
                        + ":not(.react-datepicker__day--outside-month)"
        );

        click(day);
    }


    // Get Date of Birth
    public String getDateOfBirth() {
        return driver.findElement(dateOfBirth)
                .getAttribute("value");
    }


    // Subject
    public void selectSubject(String subject) {

        sendKeys(subjects, subject);

        driver.findElement(subjects)
                .sendKeys(Keys.ENTER);
    }


    // Hobby
    public void selectReadingHobby() {
        click(readingHobby);
    }


    // Address
    public void enterAddress(String value) {
        sendKeys(address, value);
    }


    // State
    public void selectState(String value) {

        sendKeys(stateInput, value);

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(stateInput)
        ).sendKeys(Keys.ENTER);
    }


    // City
    public void selectCity(String value) {

        sendKeys(cityInput, value);

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(cityInput)
        ).sendKeys(Keys.ENTER);
    }


    // Submit Form
    public void submitForm() {
        click(submitButton);
    }


    // Get Submission Result
    public String getResultHeading() {
        return getText(resultHeading);
    }
}
