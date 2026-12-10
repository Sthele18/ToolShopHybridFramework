
package com.ToolShopHybridFramework.base;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.Select;

import com.ToolShopHybridFramework.exceptions.InvalidBrowserError;
import com.ToolShopHybridFramework.exceptions.NosuchLocatorException;



public class Keyword {
	
	//public static RemoteWebDriver driver;
	//RemoteWebDriver driver;
	
	public void openBrowser(String browserName) {
		if (browserName.equalsIgnoreCase("Chrome")) {
			
			 ChromeOptions options = new ChromeOptions();

		      Map<String, Object> prefs = new HashMap<>();

	           
				/*
				 * prefs.put("autofill.credit_card_enabled", false);
				 * prefs.put("credentials_enable_service", false);
				 * prefs.put("profile.password_manager_enabled", false);
				 * prefs.put("profile.password_manager_leak_detection", false);
				 * 
				 * options.addArguments("--disable-features=AutofillServerCommunication");
				 */
		      
		      
	            prefs.put("autofill.profile_enabled", false);
	            prefs.put("autofill.enabled", false);
	            options.setExperimentalOption("prefs", prefs);
	            
			//driver = new ChromeDriver(options);
			DriverManager.setDriver(new ChromeDriver(options));
			
			
		} else if (browserName.equalsIgnoreCase("firefox")) 
		{
			//driver = new FirefoxDriver();
			DriverManager.setDriver(new FirefoxDriver());
		} 
		else if (browserName.equalsIgnoreCase("Safari"))
         {
			//driver = new SafariDriver();
			DriverManager.setDriver(new SafariDriver());
		} 
		else 
		{
			throw new InvalidBrowserError(browserName);
		}
		
	//	DriverManager.setDriver(driver);
	}
	
	
	
	public void closeBrowser()
	{
		 RemoteWebDriver driver = DriverManager.getDriver();
		
		//driver.close();
		 if (driver != null) {
		        driver.quit();
		        driver = null;
		        DriverManager.setDriver(null);
		    }
	}
	
	public void openUrl(String url)
	{
		//driver.get(url);
		 DriverManager.getDriver().get(url);
	}
	
	

	
	 public static By getBy(String locator) throws NosuchLocatorException
		
		{
		 String locatorType=locator.split(">>")[0];
		 String locatorValue=locator.split(">>")[1];
			
			if (locatorType.equalsIgnoreCase("id")) {
				return By.id(locatorValue);
			} else if (locatorType.equalsIgnoreCase("name")) {
				return By.name(locatorValue);
			} else if (locatorType.equalsIgnoreCase("xpath")) {
				return By.xpath(locatorValue);
			} else if (locatorType.equalsIgnoreCase("className")) {
				return By.className(locatorValue);
			}
			 else if (locatorType.equalsIgnoreCase("cssSelector")) {
				 return By.cssSelector(locatorValue);
			} else if (locatorType.equalsIgnoreCase("linkText")) {
				return By.linkText(locatorValue);
			} else if (locatorType.equalsIgnoreCase("partialLinkText")) {
				return By.partialLinkText(locatorValue);
			} else if (locatorType.equalsIgnoreCase("tagName")) {
				return By.tagName(locatorValue);
			}
			 else {
			        throw new NosuchLocatorException(locator);
			    }
		}
		
	 public static WebElement getElement(String locator) throws NosuchLocatorException
	 {
		 return DriverManager.getDriver().findElement(getBy(locator));
	 }
	
	public static void onclick(String locator) throws NosuchLocatorException
	{
		getElement(locator).click();
		
	}
	
	public static void enterText(String locator,String text) throws NosuchLocatorException
	{
		
		getElement(locator).sendKeys(text);
		
		
	}
	
	public static void selectdropdownele(String locator,int index) throws NosuchLocatorException
	{
		Keyword.getElement(locator).click();
		Select ele=new Select(Keyword.getElement(locator));
		ele.selectByIndex(index);
		
		
	}
	
	
	public static String getTextfromElement(String locator) throws NosuchLocatorException
	{
		return getElement(locator).getText();
	}
	
	
	
	//-------------------------------------------------------------------------
	
	public static void onclick(WebElement element) 
	{
		element.click();
	}
	
	
	public static void enterText(WebElement element,String text) 
	{	
		element.sendKeys(text);		
	}

	public static void selectdropdownele(WebElement element,int index) 
	{
		element.click();
		Select ele=new Select(element);
		ele.selectByIndex(index);
	}
	
	public static String getTextfromElement(WebElement element) 
	{
		return element.getText();
	}
}
