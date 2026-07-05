@radioButton
Feature: Radio Button Selection

Radio Button page allows users to select available options
and see the selected result.

Rule: Selected option should be displayed back to the user

  Background:
    Given the user is on the radio button page

  @debug @ui
  Scenario: User selects yes radio option
    When the user selects "Yes" radio option
    Then the selected radio result should be "Yes"

  @ui @regression @radio
  Scenario Outline: User selects available radio options
    When the user selects "<option>" radio option
    Then the selected radio result should be "<option>"

    Examples:
      | option     |
      | Yes        |
      | Impressive |