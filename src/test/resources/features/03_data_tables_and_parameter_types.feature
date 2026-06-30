@advancedData
Feature: Data Tables and custom parameter types
  Data Tables pass structured data into one step. Custom parameter types convert readable text into Java objects.

  @ui @practiceForm @regression
  Scenario: Submit practice form with a DataTable converted to a POJO
    Given the user is on the practice form page
    When the student submits the following registration details:
      | firstName | lastName | gender | mobile     | subject | hobby  |
      | Sameer    | Shaik    | Male   | 9876543210 | Maths   | Sports |
    Then the confirmation table should contain:
      | Student Name | Sameer Shaik |
      | Gender       | Male         |
      | Mobile       | 9876543210   |
      | Subjects     | Maths        |
      | Hobbies      | Sports       |

  @ui @parameterType
  Scenario Outline: Custom gender parameter type is converted to enum
    Given the user is on the practice form page
    When the student selects <gender> gender in the practice form
    Then the confirmation gender should be <gender>

    Examples:
      | gender |
      | Male   |
      | Female |
      | Other  |
