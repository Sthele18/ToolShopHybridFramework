package com.ToolShopHybridFramework.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ToolShopHybridFramework.base.DriverManager;
import com.ToolShopHybridFramework.base.Keyword;
import com.ToolShopHybridFramework.utils.TestData;
import com.ToolShopHybridFramework.utils.WaitFor;

public class LoginPage {
	

	
	
	
	//public static String password1="Siddhi@1194";
	
	//public static String updatedpassword="Siddhi@119411";
	
	
	

	//@FindBy(id ="email")
	//WebElement emailaddresstxtbxlogin;
	
	@FindBy(css ="#email")
	WebElement emailaddresstxtbxlogin;

	//@FindBy(xpath="//input[@placeholder=\"Your password\"]")
	//WebElement passwordtxtbxlogin;
	
	@FindBy(css="#password")
	WebElement passwordtxtbxlogin;
	
	//@FindBy(xpath="//input[@data-test=\"login-submit\"]")
	//WebElement loginbtn;
	
	
	@FindBy(css = ".btnSubmit")
	WebElement loginbtn;
	
	

	@FindBy(css="div.help-block")
	WebElement invlidCredentialsFinalErrorMsg;
	
	
	@FindBy(css="div#email-error>div")
	WebElement invlidEmailFormatErrorMsg;
	
	@FindBy(css="div#email-error>div")
	WebElement nullEmailErrorMsg;
	
	@FindBy(css="div#password-error>div")
	WebElement nullPasswordErrorMsg;
	
	
	public LoginPage()
	{
		//PageFactory.initElements(Keyword.driver,this);
		PageFactory.initElements(DriverManager.getDriver(), this);
	}
	
	
	public void entervalidEmailAddress()
	{
		WaitFor.visibilityOfElement(emailaddresstxtbxlogin);
		
		Keyword.enterText(emailaddresstxtbxlogin,TestData.randommailID);
		//  Keyword.enterText(emailaddresstxtbxlogin, TestData.getRandomEmail());
	}
	
	
	public void entervalidPassword()
	{
		WaitFor.visibilityOfElement(passwordtxtbxlogin);
		Keyword.enterText(passwordtxtbxlogin,TestData.password1);
	}
	
	public void clickonLoginbtn()
	{
		WaitFor.visibilityOfElement(loginbtn);
		WaitFor.elementToBeClickable(loginbtn);
		Keyword.onclick(loginbtn);
		//WaitFor.waitForUrlContains("com/account");
	}

	
	public void enterInvalidEmailAdd()
	{
		WaitFor.visibilityOfElement(emailaddresstxtbxlogin);
		
		Keyword.enterText(emailaddresstxtbxlogin,TestData.invalidPassword);
	}
	
	
	public void enterInvalidPassword()
	{
		WaitFor.visibilityOfElement(passwordtxtbxlogin);
		Keyword.enterText(passwordtxtbxlogin,TestData.invalidPassword);
	}
	
	public String getInvalidcredentialsMessage() {

	    WaitFor.visibilityOfElement(invlidCredentialsFinalErrorMsg);
	    return Keyword.getTextfromElement(invlidCredentialsFinalErrorMsg);
	}
	
	public String getInvalidEmailFormatErrorMsg() {

	    WaitFor.visibilityOfElement(invlidEmailFormatErrorMsg);
	    return Keyword.getTextfromElement(invlidEmailFormatErrorMsg);
	}
	
	public String getnullEmailErrorMsg() {

	    WaitFor.visibilityOfElement(nullEmailErrorMsg);
	    return Keyword.getTextfromElement(nullEmailErrorMsg);
	}
	
	
	
	public String getnullPasswordErrorMsg() {

	    WaitFor.visibilityOfElement(nullPasswordErrorMsg);
	    return Keyword.getTextfromElement(nullPasswordErrorMsg);
	}


	public void login(String email, String password) {

	    Keyword.enterText(emailaddresstxtbxlogin, email);

	    Keyword.enterText(passwordtxtbxlogin, password);

	    Keyword.onclick(loginbtn);
	}
}
