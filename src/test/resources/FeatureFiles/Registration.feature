Feature: User Registration 

   
  
  
    Scenario: Verify registration with valid details
    Given User is on registration page
    When User enters all valid mandatory registration details
    And User clicks on Registration button
    Then User should be redirected to Login page


  Scenario: Verify registration with blank first name
    Given User is on registration page
    When User enters registration details with blank first name
    And User clicks on Registration button
    Then First name validation message should be displayed

  Scenario: Verify registration with blank last name
    Given User is on registration page
    When User enters registration details with blank last name
    And User clicks on Registration button
    Then Last name validation message should be displayed

    Scenario: Verify registration with blank email
    Given User is on registration page
    When User enters registration details with blank email
    And User clicks on Registration button
    Then Email validation message should be displayed
    
    
    Scenario: Verify registration with blank dateOfBirth
    Given User is on registration page
    When User enters registration details with blank date of birth
    And User clicks on Registration button
    Then Date of birth validation message should be displayed
    
     Scenario: Verify registration with blank password
    Given User is on registration page
    When User enters registration details with blank password
    And User clicks on Registration button
    Then Password validation message should be displayed

    Scenario: Verify registration with blank phoneNo
    Given User is on registration page
    When User enters registration details with blank phone Number
    And User clicks on Registration button
    Then Phone number validation message should be displayed
    
  
    
    Scenario: Verify registration with blank mandatory fields
    Given User is on registration page
    When User enters all valid mandatory registration details as blank
    And User clicks on Registration button
    Then User should not be redirected to Login page


    Scenario: Verify registration with invalid email
    Given User is on registration page
    When User enters registration details with Invalid email
    And User clicks on Registration button
    Then Invalid Email validation message should be displayed
   
   
   
    
    
    
    
    

 
  
