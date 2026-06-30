package com.demoqa.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "@target/rerun.txt",
        glue = {"com.demoqa.hooks", "com.demoqa.stepdefinitions", "com.demoqa.types"},
        plugin = {
                "pretty",
                "html:target/cucumber-rerun-report.html",
                "json:target/cucumber-rerun.json"
        },
        monochrome = true
)
public class FailedRunner extends AbstractTestNGCucumberTests {
}
