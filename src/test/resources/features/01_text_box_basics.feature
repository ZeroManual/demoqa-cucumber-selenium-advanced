@textBox
Feature: Text Box basics
  Text Box allows users to submit personal details and view submitted output.

  Rule: Submitted values should be displayed back to the user

    Background:
      Given the user is on the text box page

    @ui @smoke @basic
    Scenario: Submitted name and email are displayed
      When the user submits full name "Shaik Sameer" and email "sameer@example.com"
      Then the submitted name should be "Shaik Sameer"
      And the submitted email should be "sameer@example.com"

    @ui @dataTable
    Scenario: Submitted addresses are displayed using a DataTable
      When the user submits complete text box details:
        | fullName         | Shaik Sameer                 |
        | email            | sameer@example.com           |
        | currentAddress   | Rajaji Nagar, Bengaluru      |
        | permanentAddress | Madanapalle, Andhra Pradesh  |
      Then the submitted current address should contain "Rajaji Nagar"
      And the submitted permanent address should contain "Madanapalle"

    @ui @keywords
    Scenario: Given When Then And But and star keywords are readable aliases
      When the user submits full name "Keyword User" and email "keyword.user@test.com"
      Then the submitted name should be "Keyword User"
      And the submitted email should be "keyword.user@test.com"
      But the submitted name should be "Keyword User"
      * the submitted email should be "keyword.user@test.com"
