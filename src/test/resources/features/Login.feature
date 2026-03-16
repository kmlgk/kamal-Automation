Feature: Validate Login/Signup Functionality of HireAccel

  Scenario: Verify if user is able to login with valid credentials
    # Steps keywords
    # Given -> Precondition (browser open, URL navigation)
    # When -> Action steps
    # Then -> Validation
    # And -> Continuation of previous step

    Given User opens Chrome browser
    And User navigates to login home page
    When User enters email id
    And User enters password
    And User clicks Login
    Then User is redirected to HomePage