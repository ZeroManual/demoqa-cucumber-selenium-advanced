@executionOrder @unit
Feature: Hooks and Background execution order
  This feature demonstrates the order in which Cucumber executes hooks, background, and scenario steps.

  Background:
    Given the background records its execution

  Scenario: Before hooks run before Background and Scenario steps
    When the scenario records its execution
    Then the execution log should contain in order:
      | BEFORE-0  |
      | BEFORE-10 |
      | BACKGROUND|
      | SCENARIO  |
