package com.demoqa.stepdefinitions;

import com.demoqa.context.ScenarioContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.math.BigDecimal;

public class ExpressionSteps {
    private final ScenarioContext context;

    public ExpressionSteps(ScenarioContext context) {
        this.context = context;
    }

    @When("the sample product {string} has quantity {int} and price {float}")
    public void theSampleProductHasQuantityAndPrice(String productName, int quantity, float price) {
        context.set("productName", productName);
        context.set("total", BigDecimal.valueOf(quantity).multiply(BigDecimal.valueOf(price)));
    }

    @When("the raw anonymous value is {}")
    public void theRawAnonymousValueIs(String rawValue) {
        context.set("rawValue", rawValue);
    }

    @Then("the calculated total should be {float}")
    public void theCalculatedTotalShouldBe(float expectedTotal) {
        BigDecimal actual = context.get("total", BigDecimal.class);
        Assert.assertEquals(actual.floatValue(), expectedTotal, 0.001f);
    }

    @Then("the raw anonymous value should be {string}")
    public void theRawAnonymousValueShouldBe(String expected) {
        Assert.assertEquals(context.get("rawValue", String.class), expected);
    }
}
