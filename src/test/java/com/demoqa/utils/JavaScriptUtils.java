package com.demoqa.utils;

import com.demoqa.factory.DriverFactory;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

public final class JavaScriptUtils {
    private JavaScriptUtils() {
    }

    public static void scrollIntoView(WebElement element) {
        ((JavascriptExecutor) DriverFactory.getDriver()).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
    }

    public static void click(WebElement element) {
        ((JavascriptExecutor) DriverFactory.getDriver()).executeScript("arguments[0].click();", element);
    }

    public static String getTextContent(WebElement element) {
        Object value = ((JavascriptExecutor) DriverFactory.getDriver()).executeScript("return arguments[0].textContent;", element);
        return value == null ? "" : value.toString().trim();
    }
}
