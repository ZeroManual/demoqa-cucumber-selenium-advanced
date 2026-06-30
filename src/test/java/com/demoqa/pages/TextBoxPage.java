package com.demoqa.pages;

import com.demoqa.utils.JavaScriptUtils;
import com.demoqa.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class TextBoxPage extends BasePage {
    private final By fullNameInput = By.id("userName");
    private final By emailInput = By.id("userEmail");
    private final By currentAddressInput = By.id("currentAddress");
    private final By permanentAddressInput = By.id("permanentAddress");
    private final By submitButton = By.id("submit");
    private final By outputName = By.id("name");
    private final By outputEmail = By.id("email");
    private final By outputCurrentAddress = By.cssSelector("#currentAddress.mb-1");
    private final By outputPermanentAddress = By.cssSelector("#permanentAddress.mb-1");

    public void open() {
        openPath("/text-box");
    }

    public void submitNameAndEmail(String fullName, String email) {
        type(fullNameInput, fullName);
        type(emailInput, email);
        click(submitButton);
    }

    public void submitCompleteDetails(String fullName, String email, String currentAddress, String permanentAddress) {
        type(fullNameInput, fullName);
        type(emailInput, email);
        type(currentAddressInput, currentAddress);
        type(permanentAddressInput, permanentAddress);
        click(submitButton);
    }

    public String submittedName() {
        return text(outputName).replace("Name:", "").trim();
    }

    public String submittedEmail() {
        return text(outputEmail).replace("Email:", "").trim();
    }

    public String submittedCurrentAddress() {
        WebElement element = WaitUtils.visible(outputCurrentAddress);
        return JavaScriptUtils.getTextContent(element).replace("Current Address :", "").trim();
    }

    public String submittedPermanentAddress() {
        WebElement element = WaitUtils.visible(outputPermanentAddress);
        return JavaScriptUtils.getTextContent(element).replace("Permananet Address :", "").trim();
    }

    public String submittedFieldValue(String field) {
        return switch (field.toLowerCase()) {
            case "name" -> submittedName();
            case "email" -> submittedEmail();
            case "current address" -> submittedCurrentAddress();
            case "permanent address" -> submittedPermanentAddress();
            default -> throw new IllegalArgumentException("Unsupported submitted field: " + field);
        };
    }
}
