
package com.automation.pages;

import com.automation.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class UploadDownloadPage extends BasePage {

    private final By uploadFile = By.id("uploadFile");
    private final By uploadedFilePath = By.id("uploadedFilePath");
    private final By downloadButton = By.id("downloadButton");

    public UploadDownloadPage(WebDriver driver) {
        super(driver);
    }

    // Upload a file
    public void uploadFile(String filePath) {
        sendKeys(uploadFile, filePath);
    }

    // Get uploaded file details
    public String getUploadedFileName() {
        return getText(uploadedFilePath);
    }

    // Download a file
    public void downloadFile() {
        click(downloadButton);
    }
}
