package com.demoqa.hooks;

import com.demoqa.context.ScenarioContext;
import com.demoqa.factory.DriverFactory;
import com.demoqa.utils.ScreenshotUtils;
import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.BeforeStep;
import io.cucumber.java.Scenario;

public class Hooks {
    private final ScenarioContext context;

    public Hooks(ScenarioContext context) {
        this.context = context;
    }

    @BeforeAll
    public static void beforeAll() {
        System.out.println("[CUCUMBER] BeforeAll: executed once before all scenarios.");
    }

    @Before(order = 0)
    public void registerScenario(Scenario scenario) {
        context.set("scenarioName", scenario.getName());
        System.out.println("[CUCUMBER] Before(order=0): " + scenario.getName());
    }

    @Before(value = "@executionOrder", order = 0)
    public void executionOrderBeforeZero() {
        context.addExecutionEvent("BEFORE-0");
    }

    @Before(value = "@executionOrder", order = 10)
    public void executionOrderBeforeTen() {
        context.addExecutionEvent("BEFORE-10");
    }

    @Before(value = "@ui", order = 20)
    public void launchBrowserForUiScenarios() {
        DriverFactory.initDriver();
    }

    @BeforeStep
    public void beforeEveryStep(Scenario scenario) {
        System.out.println("[CUCUMBER] BeforeStep: " + scenario.getName());
    }

    @AfterStep
    public void captureStepScreenshot(Scenario scenario) {
        if (scenario.getSourceTagNames().contains("@stepScreenshot") && !scenario.isFailed() && DriverFactory.isDriverInitialized()) {
            scenario.attach(ScreenshotUtils.takeScreenshotAsBytes(), "image/png", "step-screenshot");
        }
    }

    @After(value = "@executionOrder", order = 10)
    public void executionOrderAfterTen() {
        context.addExecutionEvent("AFTER-10");
        System.out.println("[CUCUMBER] After(order=10) log: " + context.getExecutionLog());
    }

    @After(value = "@executionOrder", order = 0)
    public void executionOrderAfterZero() {
        context.addExecutionEvent("AFTER-0");
        System.out.println("[CUCUMBER] After(order=0) log: " + context.getExecutionLog());
    }

    @After(value = "@ui", order = 20)
    public void attachFailureScreenshot(Scenario scenario) {
        if (scenario.isFailed()) {
            byte[] screenshot = ScreenshotUtils.takeScreenshotAsBytes();
            scenario.attach(screenshot, "image/png", scenario.getName());
            String path = ScreenshotUtils.saveScreenshot(scenario.getName());
            System.out.println("Screenshot saved at: " + path);
        }
    }

    @After(value = "@ui", order = 0)
    public void quitBrowser() {
        DriverFactory.quitDriver();
    }

    @AfterAll
    public static void afterAll() {
        System.out.println("[CUCUMBER] AfterAll: executed once after all scenarios.");
    }
}
