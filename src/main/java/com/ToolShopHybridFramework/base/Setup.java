package com.ToolShopHybridFramework.base;

import com.ToolShopHybridFramework.pages.LoginPage;
import com.ToolShopHybridFramework.pages.RegistrationPage;


import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Setup 
{

	Keyword keyword=new Keyword();
	
	@Before
	
	public void setup()
	{
		keyword.openBrowser("Chrome");
		keyword.openUrl("https://practicesoftwaretesting.com/");
		//keyword.driver.manage().window().maximize();
		 DriverManager.getDriver().manage().window().maximize();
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
