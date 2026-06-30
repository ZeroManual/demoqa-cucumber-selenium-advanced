package com.demoqa.pages;

import com.demoqa.factory.DriverFactory;
import com.demoqa.utils.ConfigReader;
import com.demoqa.utils.JavaScriptUtils;
import com.demoqa.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public abstract class BasePage {
    protected WebDriver driver() {
        return DriverFactory.getDriver();
    }

    protected void openPath(String path) {
        driver().get(ConfigReader.get("baseUrl") + path);
    }

    protected void type(By locator, String value) {
        WebElement element = WaitUtils.visible(locator);
        JavaScriptUtils.scrollIntoView(element);
        element.clear();
        element.sendKeys(value);
    }

    protected void typeAndEnter(By locator, String value) {
        WebElement element = WaitUtils.visible(locator);
        JavaScriptUtils.scrollIntoView(element);
        element.sendKeys(value);
        element.sendKeys(Keys.ENTER);
    }

    protected void click(By locator) {
        WebElement element = WaitUtils.clickable(locator);
        JavaScriptUtils.scrollIntoView(element);
        try {
            element.click();
        } catch (RuntimeException ignored) {
            JavaScriptUtils.click(element);
        }
    }

    protected String text(By locator) {
        return WaitUtils.visible(locator).getText().trim();
    }
}
