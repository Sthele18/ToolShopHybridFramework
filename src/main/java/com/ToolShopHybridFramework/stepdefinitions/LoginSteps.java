package com.ToolShopHybridFramework.stepdefinitions;

import static org.testng.Assert.assertEquals;

import com.ToolShopHybridFramework.base.DriverManager;
import com.ToolShopHybridFramework.pages.LoginPage;
import com.ToolShopHybridFramework.pages.RegistrationPage;
import com.ToolShopHybridFramework.utils.WaitFor;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {
	
	RegistrationPage registrationPage;
	LoginPage loginpage;
	
	
    @Given("User should be on login page")
	public void user_shold_be_on_login_page()
	{
    	
    	 registrationPage = new RegistrationPage();
         registrationPage.clickOnsignInLink();
         registrationPage.clickOnRegistrationlink();
         registrationPage.registerNewUser();
         WaitFor.waitForUrlContains("auth/login");
         loginpage = new LoginPage();
         
	}
    
    @Given("User should be on Login page")
	public void user_shold_be_on_Login_page()
	{
    	
    	 registrationPage = new RegistrationPage();
         registrationPage.clickOnsignInLink();
       
         WaitFor.waitForUrlContains("auth/login");
         loginpage = new LoginPage();
         
	}
    
    @When("User enter valid credentials")
    public void user_should_enter_valid_credentials()
    {
    	WaitFor.waitForUrlContains("auth/login");
    	loginpage.entervalidEmailAddress();
    	loginpage.entervalidPassword();
    	 
    }
    
    @And("Clicks on login button")
    public void user_clicks_on_loginButton()
    {
    	
    	loginpage.clickonLoginbtn();
    	 
    }
    
    @Then("User should be redirected to MyAccount Page")
    public void user_should_redirected_to_MyAccountPage()
    {
    	 WaitFor.waitForUrlContains("/account");
    	 assertEquals(DriverManager.getDriver().getCurrentUrl(),"https://practicesoftwaretesting.com/account");
    }
    
    
    @When("User enters Invalid Email and valid password")
    public void user_Enters_InvalidEmail_And_ValidPassword()
    {
    	
    	loginpage.enterInvalidEmailAdd();
    	loginpage.entervalidPassword();
    }
    
    @When("User enters valid Email and Invalid password")
    public void user_Enters_validEmail_And_InvalidPassword()
    {
    	
    	loginpage.entervalidEmailAddress();
    	loginpage.enterInvalidPassword();
    }
    
    @Then("Invalid credentials validation message should be displayed")
    public void invalid_credentialsMgs_should_displayed()
    {
    	
    	assertEquals(loginpage.getInvalidcredentialsMessage(), "Invalid email or password");
    }
    
    @Then("Invalid EmailId validation message should be displayed")
    public void invalid_EmailErrorMgs_should_displayed()
    {
    	
    	assertEquals(loginpage.getInvalidEmailFormatErrorMsg(), "Email format is invalid");
    }
    

    @When("User enters Null Email and valid password")
    public void user_Enters_NullEmail_And_validPassword()
    {
    	
    	loginpage.entervalidPassword();
    	
    }
    
    @Then("Null EmailID error message should Displayed")
    public void null_EmailId_errorMsg_should_displayed()
    {
    	
    	assertEquals(loginpage.getnullEmailErrorMsg(), "Email is required");
    }
    
    @When("User enters valid Email and blank password")
    public void user_Enters_ValidEmail_And_BlankPassword()
    {
    	
    	loginpage.entervalidEmailAddress();
    }
    
    @Then("Null Password error message should Displayed")
    public void null_Password_errorMsg_should_displayed()
    {
    	
    	assertEquals(loginpage.getnullPasswordErrorMsg(), "Password is required");
    }
    
    
   
    @When("User enters blank Email and blank password")
    public void user_Enters_BlankEmail_And_BlankPassword()
    {
    	
    }
    
    @Then("Null EmailID and Null Password error messages should Displayed")
    public void null_EmailId_and_null_Password_errorMsg_should_displayed()
    {
    	
    	assertEquals(loginpage.getnullEmailErrorMsg(), "Email is required");
    	assertEquals(loginpage.getnullPasswordErrorMsg(), "Password is required");
    }
    

    @When("User enters Invalid Email and Invalid password")
    public void user_Enters_InvalidEmail_And_InvalidPassword()
    {
    	
    	loginpage.entervalidEmailAddress();
    	loginpage.enterInvalidPassword();
    }
}
