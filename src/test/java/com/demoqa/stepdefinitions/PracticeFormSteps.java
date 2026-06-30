package com.demoqa.stepdefinitions;

import com.demoqa.context.ScenarioContext;
import com.demoqa.pages.PracticeFormPage;
import com.demoqa.types.FormData;
import com.demoqa.types.Gender;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.List;
import java.util.Map;

public class PracticeFormSteps {
    private final ScenarioContext context;
    private final PracticeFormPage practiceFormPage;

    public PracticeFormSteps(ScenarioContext context, PracticeFormPage practiceFormPage) {
        this.context = context;
        this.practiceFormPage = practiceFormPage;
    }

    @Given("the user is on the practice form page")
    public void theUserIsOnThePracticeFormPage() {
        practiceFormPage.open();
    }

    @When("the student submits the following registration details:")
    public void theStudentSubmitsTheFollowingRegistrationDetails(List<FormData> rows) {
        FormData data = rows.get(0);
        context.set("formData", data);
        practiceFormPage.submitForm(data);
    }

    @When("the student selects {gender} gender in the practice form")
    public void theStudentSelectsGenderInThePracticeForm(Gender gender) {
        FormData data = new FormData("Sameer", "Shaik", gender, "9876543210", "Maths", "Sports");
        context.set("formData", data);
        practiceFormPage.submitForm(data);
    }

    @Then("the confirmation table should contain:")
    public void theConfirmationTableShouldContain(DataTable table) {
        Map<String, String> expectedValues = table.asMap(String.class, String.class);
        expectedValues.forEach((label, expected) ->
                Assert.assertEquals(practiceFormPage.confirmationValue(label), expected, "Mismatch for confirmation label: " + label));
    }

    @Then("the confirmation gender should be {gender}")
    public void theConfirmationGenderShouldBe(Gender gender) {
        Assert.assertEquals(practiceFormPage.confirmationValue("Gender"), gender.displayName());
    }
}
