
package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.pages.UploadDownloadPage;
import com.automation.utils.ConfigReader;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class UploadDownloadTest extends BaseTest {

    // File Upload Test
    @Test(groups = "upload")
    public void uploadFileTest() {

        UploadDownloadPage page = new UploadDownloadPage(getDriver());

        // Open Upload and Download page
        getDriver().get(ConfigReader.getProperty("upload-download.url"));

        // Get sample file path
        String filePath = Paths.get(
                System.getProperty("user.dir"),
                "src",
                "test",
                "resources",
                "sample-upload.txt"
        ).toString();

        // Upload file
        page.uploadFile(filePath);

        // Verify uploaded file name
        String uploadedFileName = page.getUploadedFileName();

        System.out.println("Uploaded File: " + uploadedFileName);

        Assert.assertTrue(
                uploadedFileName.contains("sample-upload.txt"),
                "File upload failed"
        );
    }

    // File Download Test
    @Test(groups = "download")
    public void downloadFileTest() throws Exception {

        UploadDownloadPage page = new UploadDownloadPage(getDriver());

        // Open Upload and Download page
        getDriver().get(ConfigReader.getProperty("upload-download.url"));

        // Get download directory
        Path downloadDirectory = Paths.get(
                System.getProperty("user.dir"),
                ConfigReader.getProperty("download.directory")
        );

        // Expected downloaded file
        Path downloadedFile = downloadDirectory.resolve("sampleFile.jpeg");

        // Remove previous download if present
        Files.deleteIfExists(downloadedFile);

        // Click download
        page.downloadFile();

        // Wait up to 15 seconds for download
        long endTime = System.currentTimeMillis() + 15000;

        while (System.currentTimeMillis() < endTime) {

            if (Files.exists(downloadedFile) && Files.size(downloadedFile) > 0) {
                break;
            }

            Thread.sleep(500);
        }

        // Verify downloaded file
        Assert.assertTrue(
                Files.exists(downloadedFile),
                "Downloaded file does not exist"
        );

        Assert.assertTrue(
                Files.size(downloadedFile) > 0,
                "Downloaded file is empty"
        );

        System.out.println("Downloaded File: " + downloadedFile);
    }
}
