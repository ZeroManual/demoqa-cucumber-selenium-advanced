package com.demoqa.stepdefinitions;

import com.demoqa.pages.RadioButtonPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class RadioButtonSteps {

    private final RadioButtonPage radioButtonPage;

    public RadioButtonSteps(RadioButtonPage radioButtonPage) {
        this.radioButtonPage = radioButtonPage;
    }

    @Given("the user is on the radio button page")
    public void theUserIsOnTheRadioButtonPage() {
        radioButtonPage.open();
    }

    @When("the user selects {string} radio option")
    public void theUserSelectsRadioOption(String option) {
        radioButtonPage.selectOption(option);
    }

    @Then("the selected radio result should be {string}")
    public void theSelectedRadioResultShouldBe(String expectedResult) {
        Assert.assertEquals(
                radioButtonPage.selectedResult(),
                expectedResult,
                "Selected radio result is not matching"
        );
    }
}