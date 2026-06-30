package com.demoqa.pages;

import com.demoqa.types.FormData;
import com.demoqa.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class PracticeFormPage extends BasePage {
    private final By firstNameInput = By.id("firstName");
    private final By lastNameInput = By.id("lastName");
    private final By mobileInput = By.id("userNumber");
    private final By subjectInput = By.id("subjectsInput");
    private final By submitButton = By.id("submit");
    private final By modalContent = By.className("modal-content");
    private final By modalRows = By.cssSelector(".modal-body table tr");

    public void open() {
        openPath("/automation-practice-form");
    }

    public void submitForm(FormData data) {
        type(firstNameInput, data.firstName());
        type(lastNameInput, data.lastName());
        click(By.xpath("//label[normalize-space()='" + data.gender().displayName() + "']"));
        type(mobileInput, data.mobile());
        typeAndEnter(subjectInput, data.subject());
        click(By.xpath("//label[normalize-space()='" + data.hobby() + "']"));
        click(submitButton);
        WaitUtils.visible(modalContent);
    }

    public String confirmationValue(String label) {
        List<WebElement> rows = driver().findElements(modalRows);
        for (WebElement row : rows) {
            List<WebElement> cells = row.findElements(By.tagName("td"));
            if (cells.size() == 2 && cells.get(0).getText().trim().equalsIgnoreCase(label)) {
                return cells.get(1).getText().trim();
            }
        }
        throw new IllegalArgumentException("Confirmation label was not found: " + label);
    }
}
