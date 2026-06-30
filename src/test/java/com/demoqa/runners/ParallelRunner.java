package com.demoqa.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.demoqa.hooks", "com.demoqa.stepdefinitions", "com.demoqa.types"},
        plugin = {
                "pretty",
                "html:target/cucumber-parallel-report.html",
                "json:target/cucumber-parallel.json"
        },
        monochrome = true
)
public class ParallelRunner extends AbstractTestNGCucumberTests {
    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
