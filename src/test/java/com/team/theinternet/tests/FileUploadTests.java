package com.team.theinternet.tests;

import com.team.theinternet.base.BaseTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Student 5 - File Upload")
class FileUploadTests extends BaseTest {
    private String uploadFile(String fileName) {
        open("/upload");
        Path file = Path.of("src", "test", "resources", "uploads", fileName).toAbsolutePath();
        driver.findElement(By.id("file-upload")).sendKeys(file.toString());
        driver.findElement(By.id("file-submit")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("uploaded-files")));
        return driver.findElement(By.id("uploaded-files")).getText();
    }

    @Test
    @DisplayName("TC-UPLOAD-01: Upload a standard text file")
    void standardTextFileCanBeUploaded() {
        assertEquals("sample.txt", uploadFile("sample.txt"));
    }

    @Test
    @DisplayName("TC-UPLOAD-02: Upload an empty file")
    void emptyFileCanBeUploaded() {
        assertEquals("empty.txt", uploadFile("empty.txt"));
    }

    @Test
    @DisplayName("TC-UPLOAD-03: Upload a file whose name contains spaces")
    void fileNameWithSpacesCanBeUploaded() {
        assertEquals("sample file with spaces.txt", uploadFile("sample file with spaces.txt"));
    }
}
