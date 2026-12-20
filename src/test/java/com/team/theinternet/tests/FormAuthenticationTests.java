package com.team.theinternet.tests;

import com.team.theinternet.base.BaseTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Student 1 - Form Authentication")
class FormAuthenticationTests extends BaseTest {
    private static final String USERNAME = "tomsmith";
    private static final String PASSWORD = "SuperSecretPassword!";

    private void submitLogin(String username, String password) {
        open("/login");
        driver.findElement(By.id("username")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.cssSelector("button[type='submit']")).click();
    }

    @Test
    @DisplayName("TC-LOGIN-01: Login with valid credentials")
    void validCredentialsShouldOpenSecureArea() {
        submitLogin(USERNAME, PASSWORD);
        WebElement flash = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("flash")));
        assertTrue(flash.getText().contains("You logged into a secure area!"));
        assertTrue(driver.getCurrentUrl().endsWith("/secure"));
    }

    @Test
    @DisplayName("TC-LOGIN-02: Invalid username should be rejected")
    void invalidUsernameShouldBeRejected() {
        submitLogin("wrong-user", PASSWORD);
        WebElement flash = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("flash")));
        assertTrue(flash.getText().contains("Your username is invalid!"));
        assertTrue(driver.getCurrentUrl().endsWith("/login"));
    }

    @Test
    @DisplayName("TC-LOGIN-03: Invalid password should be rejected")
    void invalidPasswordShouldBeRejected() {
        submitLogin(USERNAME, "wrong-password");
        WebElement flash = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("flash")));
        assertTrue(flash.getText().contains("Your password is invalid!"));
        assertTrue(driver.getCurrentUrl().endsWith("/login"));
    }

    @Test
    @DisplayName("TC-LOGIN-04: Empty credentials should be rejected")
    void emptyCredentialsShouldBeRejected() {
        submitLogin("", "");
        WebElement flash = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("flash")));
        assertTrue(flash.getText().contains("Your username is invalid!"));
        assertTrue(driver.getCurrentUrl().endsWith("/login"));
    }
}
