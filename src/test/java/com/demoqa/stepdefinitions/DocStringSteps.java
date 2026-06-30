package com.demoqa.stepdefinitions;

import com.demoqa.context.ScenarioContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.Arrays;

public class DocStringSteps {
    private final ScenarioContext context;

    public DocStringSteps(ScenarioContext context) {
        this.context = context;
    }

    @When("the user prepares this text content:")
    public void theUserPreparesThisTextContent(String textContent) {
        context.set("textContent", textContent);
    }

    @Then("the text content should contain {string}")
    public void theTextContentShouldContain(String expectedText) {
        String textContent = context.get("textContent", String.class);
        Assert.assertTrue(textContent.contains(expectedText));
    }

    @Then("the text content line count should be {int}")
    public void theTextContentLineCountShouldBe(int expectedLineCount) {
        String textContent = context.get("textContent", String.class);
        long actualLineCount = Arrays.stream(textContent.split("\\R")).filter(line -> !line.isBlank()).count();
        Assert.assertEquals(actualLineCount, expectedLineCount);
    }
}
