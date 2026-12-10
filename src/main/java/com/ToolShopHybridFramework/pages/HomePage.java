package com.ToolShopHybridFramework.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ToolShopHybridFramework.base.DriverManager;


public class HomePage {
	
	@FindBy(id ="email")
	WebElement emailaddresstxtbxlogin;
	

	@FindBy(xpath="//input[@placeholder=\"Your password\"]")
	WebElement passwordtxtbxlogin;
	
	@FindBy(xpath="//input[@data-test=\"login-submit\"]")
	WebElement loginbtn;
	
	
	public HomePage()
	{
		PageFactory.initElements(DriverManager.getDriver(),this);
	}

}
