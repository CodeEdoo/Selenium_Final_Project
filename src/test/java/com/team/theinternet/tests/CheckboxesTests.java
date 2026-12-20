package com.team.theinternet.tests;

import com.team.theinternet.base.BaseTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Student 2 - Checkboxes")
class CheckboxesTests extends BaseTest {
    private List<WebElement> checkboxes() {
        open("/checkboxes");
        return driver.findElements(By.cssSelector("input[type='checkbox']"));
    }

    @Test
    @DisplayName("TC-CHECK-01: Verify initial checkbox states")
    void initialStatesShouldMatchPageDefaults() {
        List<WebElement> boxes = checkboxes();
        assertEquals(2, boxes.size());
        assertFalse(boxes.get(0).isSelected(), "Checkbox 1 should initially be unchecked");
        assertTrue(boxes.get(1).isSelected(), "Checkbox 2 should initially be checked");
    }

    @Test
    @DisplayName("TC-CHECK-02: Check the first checkbox")
    void firstCheckboxCanBeChecked() {
        List<WebElement> boxes = checkboxes();
        assertFalse(boxes.get(0).isSelected(), "Precondition: checkbox 1 starts unchecked");
        boxes.get(0).click();
        assertTrue(boxes.get(0).isSelected(), "Checkbox 1 should be checked after clicking");
    }

    @Test
    @DisplayName("TC-CHECK-03: Uncheck the second checkbox")
    void secondCheckboxCanBeUnchecked() {
        List<WebElement> boxes = checkboxes();
        assertTrue(boxes.get(1).isSelected(), "Precondition: checkbox 2 starts checked");
        boxes.get(1).click();
        assertFalse(boxes.get(1).isSelected(), "Checkbox 2 should be unchecked after clicking");
    }
}
