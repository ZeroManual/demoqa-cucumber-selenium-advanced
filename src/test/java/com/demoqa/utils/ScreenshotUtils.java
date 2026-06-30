package com.demoqa.utils;

import com.demoqa.factory.DriverFactory;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class ScreenshotUtils {
    private ScreenshotUtils() {
    }

    public static byte[] takeScreenshotAsBytes() {
        return ((TakesScreenshot) DriverFactory.getDriver()).getScreenshotAs(OutputType.BYTES);
    }

    public static String saveScreenshot(String scenarioName) {
        String safeName = scenarioName.replaceAll("[^a-zA-Z0-9.-]", "_");
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String screenshotDirectory = ConfigReader.get("screenshotPath");

        try {
            Files.createDirectories(Path.of(screenshotDirectory));
            File source = ((TakesScreenshot) DriverFactory.getDriver()).getScreenshotAs(OutputType.FILE);
            File destination = Path.of(screenshotDirectory, safeName + "_" + timestamp + ".png").toFile();
            FileUtils.copyFile(source, destination);
            return destination.getAbsolutePath();
        } catch (IOException exception) {
            throw new RuntimeException("Unable to save screenshot for scenario: " + scenarioName, exception);
        }
    }
}
