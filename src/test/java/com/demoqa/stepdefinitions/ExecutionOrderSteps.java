package com.demoqa.stepdefinitions;

import com.demoqa.context.ScenarioContext;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.List;

public class ExecutionOrderSteps {
    private final ScenarioContext context;

    public ExecutionOrderSteps(ScenarioContext context) {
        this.context = context;
    }

    @Given("the background records its execution")
    public void theBackgroundRecordsItsExecution() {
        context.addExecutionEvent("BACKGROUND");
    }

    @When("the scenario records its execution")
    public void theScenarioRecordsItsExecution() {
        context.addExecutionEvent("SCENARIO");
    }

    @Then("the execution log should contain in order:")
    public void theExecutionLogShouldContainInOrder(DataTable table) {
        List<String> expected = table.asList(String.class);
        Assert.assertEquals(context.getExecutionLog().subList(0, expected.size()), expected);
    }
}
