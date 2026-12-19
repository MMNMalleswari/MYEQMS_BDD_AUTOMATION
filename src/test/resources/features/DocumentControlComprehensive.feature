@smoke
Feature: My-eQMS Document Control Comprehensive Suite

  Background:
    Given user opens the My-eQMS try page

  Rule: Document Control entry and workspace navigation

    @navigation
    Scenario: Verify Document Control option and open workspace
      When user checks the Document Control option
      Then Document Control heading should be "Document control"
      And Document Control option should be visible
      * user selects Document Control
      Then Document Control workspace should open
      And workspace heading should be "Procedures & forms"

    @actions
    Scenario: Multi-tab handling and browser navigation
      When user opens Document Control in a new tab
      Then there should be 2 browser tabs open
      And user switches to tab index 1
      * user switches back to tab index 0
      And user navigates to "https://demo.my-eqms.com/documents"
      * user navigates back and forward in browser history
      Then URL should contain "/documents"

  Rule: Workspace filters and search interactions

    @filters
    Scenario Outline: Filter documents by department value
      Given user is on the Document Control workspace
      When user selects department value "<deptValue>"
      Then selected department value should be "<deptValue>"

      Examples:
        | deptValue |
        | QA        |
        | QMS       |
        | MFG       |

    @actions
    Scenario: Perform search using keyboard actions and capture screenshot
      Given user is on the Document Control workspace
      When user searches for "SOP" using keyboard actions
      And user captures a screenshot named "documents_search"
      Then search input value should be "SOP"
