package com.team.theinternet.tests;

import com.team.theinternet.base.BaseTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Student 4 - JavaScript Alerts")
class JavaScriptAlertsTests extends BaseTest {
    private void openAlerts() { open("/javascript_alerts"); }

    @Test
    @DisplayName("TC-ALERT-01: Accept JavaScript alert")
    void alertCanBeAccepted() {
        openAlerts();
        driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        assertEquals("I am a JS Alert", alert.getText());
        alert.accept();
        assertEquals("You successfully clicked an alert", driver.findElement(By.id("result")).getText());
    }

    @Test
    @DisplayName("TC-ALERT-02: Accept JavaScript confirmation")
    void confirmationCanBeAccepted() {
        openAlerts();
        driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
        wait.until(ExpectedConditions.alertIsPresent()).accept();
        assertEquals("You clicked: Ok", driver.findElement(By.id("result")).getText());
    }

    @Test
    @DisplayName("TC-ALERT-03: Dismiss JavaScript confirmation")
    void confirmationCanBeDismissed() {
        openAlerts();
        driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
        wait.until(ExpectedConditions.alertIsPresent()).dismiss();
        assertEquals("You clicked: Cancel", driver.findElement(By.id("result")).getText());
    }

    @Test
    @DisplayName("TC-ALERT-04: Enter text into JavaScript prompt")
    void promptAcceptsEnteredText() {
        openAlerts();
        driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
        Alert prompt = wait.until(ExpectedConditions.alertIsPresent());
        prompt.sendKeys("Selenium test input");
        prompt.accept();
        assertEquals("You entered: Selenium test input", driver.findElement(By.id("result")).getText());
    }
}
