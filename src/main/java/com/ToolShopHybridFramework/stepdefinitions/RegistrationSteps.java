
package com.ToolShopHybridFramework.stepdefinitions;

import static org.testng.Assert.assertEquals;

import com.ToolShopHybridFramework.base.DriverManager;

import com.ToolShopHybridFramework.pages.RegistrationPage;
import com.ToolShopHybridFramework.utils.WaitFor;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class RegistrationSteps {

    RegistrationPage registrationPage;

    
    @Given("User is on registration page")
    public void user_is_on_the_registration_page()  {

        registrationPage = new RegistrationPage();
        registrationPage.clickOnsignInLink();
        registrationPage.clickOnRegistrationlink();
    }

    
    @When("User enters all valid mandatory registration details")
    public void user_enters_all_mandatory_registration_details() {

        registrationPage.entervalidFirstname();
        registrationPage.entervalidLasttname();
        registrationPage.entervalidDateOfBirth();
        registrationPage.selectCountryfromdrp();
        registrationPage.entervalidPostalCode();
        registrationPage.entervalidHouseNumber();
        registrationPage.entervalidPhoneNumber();
        registrationPage.entervalidEmailAddress2();
        registrationPage.entervalidPassword();
    }
    
    //Blank all mandatory fields
    @When("User enters all valid mandatory registration details as blank")
    public void user_enters_all_mandatory_registration_details_as_blank() {

       
    }
    
    // Blank Date of Birth
    @When("User enters registration details with blank date of birth")
    public void user_enters_registration_details_with_blank_date_of_birth() {

        registrationPage.entervalidFirstname();
        registrationPage.entervalidLasttname();
        registrationPage.selectCountryfromdrp();
        registrationPage.entervalidPostalCode();
        registrationPage.entervalidHouseNumber();
        registrationPage.entervalidPhoneNumber();
        registrationPage.entervalidEmailAddress();
        registrationPage.entervalidPassword();
    }
    
    // Blank first name
    @When("User enters registration details with blank first name")
    public void user_enters_registration_details_with_blank_first_name() {

        registrationPage.entervalidLasttname();
        registrationPage.entervalidDateOfBirth();
        registrationPage.selectCountryfromdrp();
        registrationPage.entervalidPostalCode();
        registrationPage.entervalidHouseNumber();
        registrationPage.entervalidPhoneNumber();
        registrationPage.entervalidEmailAddress();
        registrationPage.entervalidPassword();
    }
    
    // Blank last name
    @When("User enters registration details with blank last name")
    public void user_enters_registration_details_with_blank_last_name() {

        registrationPage.entervalidFirstname();
        registrationPage.entervalidDateOfBirth();
        registrationPage.selectCountryfromdrp();
        registrationPage.entervalidPostalCode();
        registrationPage.entervalidHouseNumber();
        registrationPage.entervalidPhoneNumber();
        registrationPage.entervalidEmailAddress();
        registrationPage.entervalidPassword();
    }
    
   // Blank email
    @When("User enters registration details with blank email")
    public void user_enters_registration_details_with_blank_email() {

        registrationPage.entervalidFirstname();
        registrationPage.entervalidLasttname();
        registrationPage.entervalidDateOfBirth();
        registrationPage.selectCountryfromdrp();
        registrationPage.entervalidPostalCode();
        registrationPage.entervalidHouseNumber();
        registrationPage.entervalidPhoneNumber();
        registrationPage.entervalidPassword();
    }
    
    // Blank email
    @When("User enters registration details with Invalid email")
    public void user_enters_registration_details_with_Invalid_email() {

        registrationPage.entervalidFirstname();
        registrationPage.entervalidLasttname();
        registrationPage.entervalidDateOfBirth();
        registrationPage.selectCountryfromdrp();
        registrationPage.entervalidPostalCode();
        registrationPage.entervalidHouseNumber();
        registrationPage.entervalidPhoneNumber();
        registrationPage.enterInvalidEmailAddress();
        registrationPage.entervalidPassword();
    }
    // Blank phone Number
    @When("User enters registration details with blank phone Number")
    public void user_enters_registration_details_with_blank_phone_Number() {

    	registrationPage.entervalidFirstname();
        registrationPage.entervalidLasttname();
        registrationPage.entervalidDateOfBirth();
        registrationPage.selectCountryfromdrp();
        registrationPage.entervalidPostalCode();
        registrationPage.entervalidHouseNumber();
        registrationPage.entervalidEmailAddress();
        registrationPage.entervalidPassword();
    }
    
    // Blank password
    @When("User enters registration details with blank password")
    public void user_enters_registration_details_with_blank_password() {

        registrationPage.entervalidFirstname();
        registrationPage.entervalidLasttname();
        registrationPage.entervalidDateOfBirth();
        registrationPage.selectCountryfromdrp();
        registrationPage.entervalidPostalCode();
        registrationPage.entervalidHouseNumber();
        registrationPage.entervalidPhoneNumber();
        registrationPage.entervalidEmailAddress();
    }
    
 
    @When("User clicks on Registration button")
    public void user_clicks_on_registration_button() 
    {
        registrationPage.clickOnregistrationBtn();
    }

    
    @Then("User should be redirected to Login page")
    public void user_should_be_redirected_to_login_page() {

    	  WaitFor.waitForUrlContains("auth/login");
        assertEquals(DriverManager.getDriver().getCurrentUrl(),"https://practicesoftwaretesting.com/auth/login" );
    }

 // Invalid registration assertion
    @Then("User should not be redirected to Login page")
    public void user_should_not_be_redirected_to_login_page() {

        assertEquals(
        		DriverManager.getDriver().getCurrentUrl(),"https://practicesoftwaretesting.com/auth/register"
        );
    }
    
    
    @Then("First name validation message should be displayed")
    public void first_name_validation_message_should_be_displayed() {
        assertEquals(registrationPage.getFirstnameErrorMessage(), "First name is required");
    }

    @Then("Last name validation message should be displayed")
    public void last_name_validation_message_should_be_displayed() {
        assertEquals(registrationPage.getLastnameErrorMessage(), "Last name is required");
    }
    
    @Then("Email validation message should be displayed")
    public void email_validation_message_should_be_displayed() {
        assertEquals(registrationPage.getEmailIdErrorMessage(), "Email is required");
    }

    @Then("Date of birth validation message should be displayed")
    public void date_of_birth_validation_message_should_be_displayed() {
        assertEquals(registrationPage.getDateOfBirthErrorMessage(), "Date of Birth is required");
    }

    @Then("Phone number validation message should be displayed")
    public void phone_number_validation_message_should_be_displayed() {
        assertEquals(registrationPage.getPhoneNoErrorMessage(), "Phone is required.");
    }

    @Then("Password validation message should be displayed")
    public void password_validation_message_should_be_displayed() {
        assertEquals(registrationPage.getPassworddErrorMessage(), "Password is required");
    }
    
    @Then("Invalid Email validation message should be displayed")
    public void InvalidEmail_validation_message_should_be_displayed() {
        assertEquals(registrationPage.getInvalidEmaildErrorMessage(), "Email format is invalid");
    }
   
    
}
