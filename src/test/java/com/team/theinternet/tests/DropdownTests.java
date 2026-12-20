package com.team.theinternet.tests;

import com.team.theinternet.base.BaseTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Student 3 - Dropdown")
class DropdownTests extends BaseTest {
    private Select dropdown() {
        open("/dropdown");
        return new Select(driver.findElement(By.id("dropdown")));
    }

    @Test
    @DisplayName("TC-DROP-01: Placeholder is selected by default")
    void placeholderShouldBeSelectedInitially() {
        Select select = dropdown();
        assertEquals("Please select an option", select.getFirstSelectedOption().getText());
    }

    @Test
    @DisplayName("TC-DROP-02: Select Option 1")
    void optionOneCanBeSelected() {
        Select select = dropdown();
        select.selectByVisibleText("Option 1");
        assertEquals("1", select.getFirstSelectedOption().getAttribute("value"));
    }

    @Test
    @DisplayName("TC-DROP-03: Select Option 2")
    void optionTwoCanBeSelected() {
        Select select = dropdown();
        select.selectByVisibleText("Option 2");
        assertEquals("2", select.getFirstSelectedOption().getAttribute("value"));
    }
}
