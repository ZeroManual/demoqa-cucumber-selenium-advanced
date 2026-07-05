package com.demoqa.pages;

import org.openqa.selenium.By;

public class RadioButtonPage extends BasePage {

    private final By resultText = By.className("text-success");

    public void open() {
        openPath("/radio-button");
    }

    public void selectOption(String option) {
        By optionLabel = By.xpath("//label[normalize-space()='" + option + "']");
        // click the associated input using the label's 'for' attribute to avoid label-click issues
        String forAttr = driver().findElement(optionLabel).getAttribute("for");
        if (forAttr != null && !forAttr.isEmpty()) {
            By inputBy = By.id(forAttr);
            click(inputBy);
        } else {
            // fallback to clicking the label if 'for' is not present
            click(optionLabel);
        }
    }

    public String selectedResult() {
        return text(resultText);
    }
}