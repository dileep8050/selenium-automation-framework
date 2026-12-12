
package com.automation.pages;

import com.automation.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class PracticeFormPage extends BasePage {

    private final By firstName = By.id("firstName");
    private final By lastName = By.id("lastName");
    private final By email = By.id("userEmail");
    private final By mobile = By.id("userNumber");
    private final By genderMale = By.cssSelector("label[for='gender-radio-1']");
    private final By dateOfBirth = By.id("dateOfBirthInput");
    private final By subjects = By.id("subjectsInput");
    private final By readingHobby = By.cssSelector("label[for='hobbies-checkbox-2']");
    private final By address = By.id("currentAddress");
    private final By state = By.id("state");
    private final By city = By.id("city");
    private final By submitButton = By.id("submit");
    private final By resultHeading = By.id("example-modal-sizes-title-lg");

    public PracticeFormPage(WebDriver driver) {
        super(driver);
    }

    public void enterFirstName(String value) {
        sendKeys(firstName, value);
    }

    public void enterLastName(String value) {
        sendKeys(lastName, value);
    }

    public void enterEmail(String value) {
        sendKeys(email, value);
    }

    public void enterMobile(String value) {
        sendKeys(mobile, value);
    }

    public void selectMaleGender() {
        click(genderMale);
    }

    public void selectDateOfBirth(String date) {

        LocalDate dob = LocalDate.parse(date, DateTimeFormatter.ofPattern("dd MMM yyyy", Locale.ENGLISH));

        click(dateOfBirth);

        By monthDropdown = By.className("react-datepicker__month-select");
        By yearDropdown = By.className("react-datepicker__year-select");

        Select monthSelect = new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(monthDropdown)));
        monthSelect.selectByValue(String.valueOf(dob.getMonthValue() - 1));
        Select yearSelect = new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(yearDropdown)));
        yearSelect.selectByVisibleText(String.valueOf(dob.getYear()));
        By day = By.cssSelector(
                ".react-datepicker__day--"
                        + String.format("%03d", dob.getDayOfMonth())
                        + ":not(.react-datepicker__day--outside-month)"
        );

        click(day);
    }

    public String getDateOfBirth() {
        return driver.findElement(dateOfBirth).getAttribute("value");
    }

    public void selectSubject(String subject) {
        sendKeys(subjects, subject);
        driver.findElement(subjects).sendKeys(
                org.openqa.selenium.Keys.ENTER
        );
    }

    public void selectReadingHobby() {
        click(readingHobby);
    }

    public void enterAddress(String value) {
        sendKeys(address, value);
    }

    public void selectState(String value) {
        click(state);
        By stateOption = By.xpath("//div[contains(@id,'react-select-3-option') and text()='" + value + "']");
        click(stateOption);
    }

    public void selectCity(String value) {
        click(city);
        By cityOption = By.xpath("//div[contains(@id,'react-select-4-option') and text()='" + value + "']");
        click(cityOption);
    }

    public void submitForm() {
        click(submitButton);
    }

    public String getResultHeading() {
        return getText(resultHeading);
    }
}
