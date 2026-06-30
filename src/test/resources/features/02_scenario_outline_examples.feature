@outline @examples
Feature: Scenario Outline and Examples
  Scenario Outline is used when the same business rule must be verified with multiple rows of data.

  Background:
    Given the user is on the text box page

  @ui @regression
  Scenario Outline: Valid users see their submitted name and email
    When the user submits full name "<fullName>" and email "<email>"
    Then the submitted name should be "<fullName>"
    And the submitted email should be "<email>"

    Examples: valid user examples
      | fullName      | email                  |
      | Sameer Shaik  | sameer.shaik@test.com  |
      | Sara Khan     | sara.khan@test.com     |

  @ui @smoke @singleExample
  Scenario Outline: Smoke example using one row
    When the user submits full name "<fullName>" and email "<email>"
    Then the submitted name should be "<fullName>"

    Examples:
      | fullName      | email                 |
      | Automation QA | automation@test.com   |
