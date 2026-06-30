package com.demoqa.stepdefinitions;

import com.demoqa.context.ScenarioContext;
import com.demoqa.pages.TextBoxPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.Map;

public class TextBoxSteps {
    private final ScenarioContext context;
    private final TextBoxPage textBoxPage;

    public TextBoxSteps(ScenarioContext context, TextBoxPage textBoxPage) {
        this.context = context;
        this.textBoxPage = textBoxPage;
    }

    @Given("the user is on the text box page")
    public void theUserIsOnTheTextBoxPage() {
        textBoxPage.open();
    }

    @When("the user submits full name {string} and email {string}")
    public void theUserSubmitsFullNameAndEmail(String fullName, String email) {
        textBoxPage.submitNameAndEmail(fullName, email);
        context.set("lastSubmittedName", fullName);
        context.set("lastSubmittedEmail", email);
    }

    @When("the user submits complete text box details:")
    public void theUserSubmitsCompleteTextBoxDetails(DataTable table) {
        Map<String, String> data = table.asMap(String.class, String.class);
        textBoxPage.submitCompleteDetails(
                data.get("fullName"),
                data.get("email"),
                data.get("currentAddress"),
                data.get("permanentAddress")
        );
    }

    @Then("the submitted name should be {string}")
    public void theSubmittedNameShouldBe(String expectedName) {
        Assert.assertEquals(textBoxPage.submittedName(), expectedName);
    }

    @Then("the submitted email should be {string}")
    public void theSubmittedEmailShouldBe(String expectedEmail) {
        Assert.assertEquals(textBoxPage.submittedEmail(), expectedEmail);
    }

    @Then("the submitted current address should contain {string}")
    public void theSubmittedCurrentAddressShouldContain(String expectedText) {
        Assert.assertTrue(textBoxPage.submittedCurrentAddress().contains(expectedText));
    }

    @Then("the submitted permanent address should contain {string}")
    public void theSubmittedPermanentAddressShouldContain(String expectedText) {
        Assert.assertTrue(textBoxPage.submittedPermanentAddress().contains(expectedText));
    }

    @Then("the submitted {word} should contain {string}")
    public void theSubmittedSingleWordFieldShouldContain(String field, String expectedValue) {
        Assert.assertTrue(textBoxPage.submittedFieldValue(field).contains(expectedValue));
    }

    @Then("^the submitted (name|email) should match regex \"([^\"]*)\"$")
    public void theSubmittedFieldShouldMatchRegex(String field, String regex) {
        Assert.assertTrue(textBoxPage.submittedFieldValue(field).matches(regex));
    }
}
