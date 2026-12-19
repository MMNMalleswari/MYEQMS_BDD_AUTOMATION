Feature: My-eQMS Document Control

  Scenario: Verify Document Control visibility
    Given user opens the My-eQMS try page
    When user checks the Document Control option
    Then Document Control option should be visible

  Scenario: Open Document Control workspace
    Given user opens the My-eQMS try page
    When user selects Document Control
    Then Document Control workspace should open

  Scenario: Verify workspace filters are displayed
    Given user is on the Document Control workspace
    Then filter controls should be visible on the workspace

  Scenario: Select a department filter on the workspace
    Given user is on the Document Control workspace
    When user selects department value "QA"
    Then selected department value should be "QA"

  Scenario: Navigate to Review queue from workspace
    Given user is on the Document Control workspace
    When user clicks Review queue
    Then URL should contain "/documents/review"
