package com.ToolShopHybridFramework.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ToolShopHybridFramework.base.DriverManager;
import com.ToolShopHybridFramework.base.Keyword;
import com.ToolShopHybridFramework.utils.WaitFor;

public class MyProfilePage {
	
	public static String updatedpassword="Siddhi@119411";
	
	 public MyProfilePage() 
	 {
	        PageFactory.initElements(DriverManager.getDriver(), this);
	 }
	 
	 
	 
	@FindBy(xpath = "//input[@formcontrolname='current_password']")
	WebElement currentPasswordtxtBx;

	@FindBy(xpath = "//input[@id='new-password']")
	WebElement newPassword;

	@FindBy(xpath = "//input[@id='new-password-confirm']")
	WebElement confirmNewPassword;

	@FindBy(xpath = "//button[text()='Change Password ']")
	WebElement changePasswordbtn;
	
	
	
	/*
	 * // Enter current password public void enterCurrentPassword() {
	 * 
	 * WaitFor.visibilityOfElement(currentPasswordtxtBx);
	 * Keyword.enterText(currentPasswordtxtBx, RegistrationPage.password1); }
	 * 
	 * // Enter new password public void enterNewPassword() {
	 * 
	 * WaitFor.visibilityOfElement(newPassword); Keyword.enterText(newPassword,
	 * updatedpassword); }
	 * 
	 * // Confirm new password public void enterConfirmNewPassword() {
	 * 
	 * WaitFor.visibilityOfElement(confirmNewPassword);
	 * Keyword.enterText(confirmNewPassword, updatedpassword); }
	 */
    
 // Enter current password
    public void enterCurrentPassword(String currentPassword) {

        WaitFor.visibilityOfElement(currentPasswordtxtBx);
        Keyword.enterText(currentPasswordtxtBx, currentPassword);
    }

    // Enter new password
    public void enterNewPassword(String newPasswordValue) {

        WaitFor.visibilityOfElement(newPassword);
        Keyword.enterText(newPassword, newPasswordValue);
    }

    // Confirm new password
    public void enterConfirmNewPassword(String confirmPassword) {

        WaitFor.visibilityOfElement(confirmNewPassword);
        Keyword.enterText(confirmNewPassword, confirmPassword);
    }


    // Click Change Password button
    public void clickChangePasswordButton() {

        WaitFor.elementToBeClickable(changePasswordbtn);
        Keyword.onclick(changePasswordbtn);
        //WaitFor.waitForUrlContains("auth/login");
    }


}
