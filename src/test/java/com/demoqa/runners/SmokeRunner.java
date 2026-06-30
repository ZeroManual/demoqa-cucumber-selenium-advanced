package com.demoqa.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.demoqa.hooks", "com.demoqa.stepdefinitions", "com.demoqa.types"},
        tags = "@smoke and not @wip",
        plugin = {
                "pretty",
                "html:target/cucumber-smoke-report.html",
                "json:target/cucumber-smoke.json"
        },
        monochrome = true
)
public class SmokeRunner extends AbstractTestNGCucumberTests {
}
