package com.ToolShopHybridFramework.stepdefinitions;

import org.testng.Assert;

import com.ToolShopHybridFramework.base.DriverManager;
import com.ToolShopHybridFramework.pages.MyAccountPage;
import com.ToolShopHybridFramework.pages.MyProfilePage;
import com.ToolShopHybridFramework.utils.TestData;
import com.ToolShopHybridFramework.utils.WaitFor;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class UserProfileSteps {
	
	
	 MyAccountPage account = new MyAccountPage();
	 MyProfilePage profile = new MyProfilePage();

	    // Open My Profile page
	    @When("the user opens the My Profile page")
	    public void openMyProfilePage() {

	        account.clickOnMyProfileIcon();
	        account.clickmyprofiledrpbtn();
	    }

	    // Enter incorrect current password
	    @When("the user enters an incorrect current password")
	    public void enterIncorrectCurrentPassword() {

	        profile.enterCurrentPassword(TestData.invalidPassword);
	    }

	    // Enter correct current password
	    @When("the user enters the current password")
	    public void enterCurrentPassword() {

	        profile.enterCurrentPassword(TestData.password1);
	    }

	    // Enter new password
	    @When("the user enters a new password")
	    public void enterNewPassword() {

	        profile.enterNewPassword(TestData.updatedpassword);
	    }

	    // Confirm new password
	    @When("the user confirms the new password")
	    public void confirmNewPassword() {

	        profile.enterConfirmNewPassword(TestData.updatedpassword);
	    }

	    // Click Change Password
	    @When("the user clicks on Change Password")
	    public void clickChangePassword() {

	        profile.clickChangePasswordButton();
	    }

	    @Then("the user should remain on the My Profile page")
	    public void verifyMyProfilePage()
	    {
	     Assert.assertFalse( DriverManager.getDriver().getCurrentUrl().contains("auth/login"), "User should not be redirected to Login page");
	    }

	    
	    @Then("the user should be redirected to Login page")
	    public void verifyLoginPage() 
	    {
	        WaitFor.waitForUrlContains("auth/login");

	        Assert.assertTrue(DriverManager.getDriver().getCurrentUrl().contains("auth/login"),"User was not redirected to Login page");
	    }

}
