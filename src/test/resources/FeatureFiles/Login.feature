Feature: User Login


    Scenario: To verify user login with valid credentials
    Given User should be on login page
    When User enter valid credentials
    And Clicks on login button
    Then User should be redirected to MyAccount Page


    Scenario: To verify user login with Invalid Email and valid password
    Given User should be on Login page
    When User enters Invalid Email and valid password
    And Clicks on login button
    Then Invalid EmailId validation message should be displayed

    Scenario: To verify user login with valid Email and Invalid password
    Given User should be on Login page
    When User enters valid Email and Invalid password
    And Clicks on login button
    Then Invalid credentials validation message should be displayed
    
    Scenario: To verify user login with blank Email and valid password
    Given User should be on Login page
    When User enters Null Email and valid password
    And Clicks on login button
    Then Null EmailID error message should Displayed
    
    Scenario: To verify user login with valid Email and blank password
    Given User should be on Login page
    When User enters valid Email and blank password
    And Clicks on login button
    Then Null Password error message should Displayed
    
     Scenario: To verify user login with blank Email and blank password
    Given User should be on Login page
    When User enters blank Email and blank password
    And Clicks on login button
    Then Null EmailID and Null Password error messages should Displayed
    
    Scenario: To verify user login with Invalid Email and Invalid password
    Given User should be on Login page
    When User enters Invalid Email and Invalid password
    And Clicks on login button
    Then Invalid credentials validation message should be displayed
    
    