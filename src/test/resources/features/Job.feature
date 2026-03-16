@job
Feature: Create Job

  Scenario: HR creates a new job successfully

    Given User is logged into HireAccel for job
    When User clicks on Jobs menu
    And User clicks on Post New Job
    And User enters job details
    And User selects application deadline
    And User selects interview rounds
    And User clicks on Create Job button
    Then Job should be created successfully