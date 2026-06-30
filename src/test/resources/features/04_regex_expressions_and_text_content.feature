@expressions
Feature: Cucumber Expressions, regular expressions, strings, numbers, and text content
  Cucumber Expressions are readable. Regex is useful when the step needs strict pattern matching.

  @ui @regex @smoke
  Scenario: Regex step validates submitted field text
    Given the user is on the text box page
    When the user submits full name "Regex User" and email "regex.user@test.com"
    Then the submitted name should match regex "Regex User"
    And the submitted email should match regex ".*@test.com"

  @unit @types
  Scenario: Built-in parameter types convert strings, integers, and floats
    When the sample product "Book" has quantity 3 and price 12.5
    Then the calculated total should be 37.5

  @unit @anonymous
  Scenario: Anonymous parameter captures raw value
    When the raw anonymous value is automation framework
    Then the raw anonymous value should be "automation framework"

  @unit @docString
  Scenario: Doc String preserves multi-line text content
    When the user prepares this text content:
      """
      DemoQA automation notes
      Use Cucumber Expressions for readable steps
      Use Regex only when strict pattern matching is necessary
      """
    Then the text content should contain "Cucumber Expressions"
    And the text content line count should be 3
