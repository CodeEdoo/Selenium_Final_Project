package com.team.theinternet.base;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;

public abstract class BaseTest {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected static final String BASE_URL = "https://the-internet.herokuapp.com";

    @BeforeEach
    protected void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized", "--disable-notifications");
        if (Boolean.parseBoolean(System.getProperty("headless", "false"))) {
            options.addArguments("--headless=new", "--window-size=1440,1000");
        }
        driver = new ChromeDriver(options); // Selenium Manager resolves the matching driver.
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    protected void open(String path) {
        driver.get(BASE_URL + path);
    }

    @AfterEach
    protected void tearDown() {
        if (driver != null) {
            try {
                Path screenshotDir = Path.of("target", "screenshots");
                Files.createDirectories(screenshotDir);
                String fileName = getClass().getSimpleName() + "-" + System.nanoTime() + ".png";
                byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                Files.write(screenshotDir.resolve(fileName), screenshot);
            } catch (IOException | RuntimeException ignored) {
                // Screenshot capture must not hide the actual test result.
            } finally {
                driver.quit();
            }
        }
    }
}
