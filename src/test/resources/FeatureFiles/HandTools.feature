
Feature: Hand Tools Category Management
         As a user I want to view product categories So that I can browse available categories

   
   
    Scenario: Verify all products displayed in Hand Tools with category
    When the user clicks on the Categories button
    And the user selects Hand Tools category
    Then all products should be displayed in Hand Tools category
    

     Scenario: Verify Categories dropdown options
 
       When the user clicks on the Categories button
       Then the Categories dropdown should be displayed
       And all product category options should be visible
      |Hand Tools|
      |Power Tools|
      |Other|
      |Special Tools|
      |Rentals|
      

  
    @HandTools @Smoke
    Scenario: Verify Hand Tools category selection
    When the user clicks on the Categories button
    And the user selects "Hand Tools" category
    Then the user should be navigated to Hand Tools category page

    @HandTools
    Scenario: Verify all Hand Tools products are displayed
    Given the user is on Hand Tools category page
    Then all available Hand Tools products should be displayed

   

    @HandTools @AddToCart
    Scenario: Add Hand Tools product to cart
    Given the user is on Hand Tools category page
    When the user selects a Hand Tools product
    And the user adds the product to cart
    Then the product should be added to cart

    @HandTools @Cart
    Scenario: Verify Hand Tools product in cart
    Given the user has added a Hand Tools product to cart
    When the user opens the cart
    Then the selected Hand Tools product should be displayed in cart


    @RegistrationRequired @HandTools @Payment
    Scenario: Complete Hand Tools purchas
    Given the user is on Hand Tools category page
    When the user selects a Hand Tools product
    And the user adds the product to cart
    And the user opens the cart
    And the user proceeds to checkout
    And the user enters checkout address details
    And the user selects an available payment method
    And the user confirms the order

    Then the order confirmation should be displayed
       
   
  

   
    
    
    