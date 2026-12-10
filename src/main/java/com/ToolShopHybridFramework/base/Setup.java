package com.ToolShopHybridFramework.base;

import com.ToolShopHybridFramework.pages.LoginPage;
import com.ToolShopHybridFramework.pages.RegistrationPage;

import com.ToolShopHybridFramework.utils.WaitFor;

import io.cucumber.java.After;
import io.cucumber.java.Before;



public class Setup 
{

	Keyword keyword=new Keyword();
	
	RegistrationPage registrationPage=new RegistrationPage();
	
	@Before(order = 0)
	
	public void setup()
	{
		
		keyword.openBrowser("Chrome");
		keyword.openUrl("https://practicesoftwaretesting.com/");
		//keyword.driver.manage().window().maximize();
		 DriverManager.getDriver().manage().window().maximize();
		 
		 
	}
	
	
	 @Before(value = "@RegistrationRequired", order = 1)
	    public void registerAndLogin() {

	        // Generate unique credentials
	       // TestData.generateCredentials();

	        RegistrationPage registrationPage =new RegistrationPage();
	        LoginPage loginPage = new LoginPage();

	        registrationPage.clickOnsignInLink();
	        registrationPage.clickOnRegistrationlink();

	        registrationPage.registerNewUser();

	        WaitFor.waitForUrlContains("auth/login");
	        // Login using the same credentials
	        

	       // loginPage.login(TestData.email, TestData.password);
	        
	        loginPage.entervalidEmailAddress();
	        loginPage.entervalidPassword();
	        loginPage.clickonLoginbtn();
	        
	        WaitFor.waitForUrlContains("/account");
	    }
	
	
	
	 @Before(value = "@LoginRequired", order = 2)
	    public void onlyLogin() {

		 RegistrationPage registrationPage =new RegistrationPage();
	        LoginPage loginPage = new LoginPage();

	        registrationPage.clickOnsignInLink();
	       
	        
	        WaitFor.waitForUrlContains("auth/login");
	        
	        
	        // Login using the same credentials
	        
	        loginPage.entervalidEmailAddress();
	        loginPage.entervalidPassword();
	        loginPage.clickonLoginbtn();
	        
	        WaitFor.waitForUrlContains("/account");
	    }
	
	@After
	public void teardown()
	{
		if (DriverManager.getDriver() != null)
		{
            DriverManager.getDriver().quit();
            DriverManager.unload();
        }
		//DriverManager.getDriver().quit();
		//keyword.closeBrowser();
	}
	

}
