package com.ToolShopHybridFramework.utils;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.ToolShopHybridFramework.base.DriverManager;

public class WaitFor {
	
	
	 public static WebDriverWait getWait() {

	        WebDriverWait wait = new WebDriverWait(
	                DriverManager.getDriver(),
	                Duration.ofSeconds(60)
	        );

	        wait.pollingEvery(Duration.ofMillis(500));
	        wait.ignoring(NoSuchElementException.class);

	        return wait;
	    }

	    public static void presenceOfElement(By element) {
	        getWait().until(ExpectedConditions.presenceOfElementLocated(element));
	    }

	    public static void visibilityOfElement(WebElement element) {
	        getWait().until(ExpectedConditions.visibilityOf(element));
	    }

	    public static void elementToBeClickable(By element) {
	        getWait().until(ExpectedConditions.elementToBeClickable(element));
	    }

	    public static void visibilityOfElement(By element) {
	        getWait().until(ExpectedConditions.visibilityOfElementLocated(element));
	    }

	    public static void elementToBeClickable(WebElement element) {
	        getWait().until(ExpectedConditions.elementToBeClickable(element));
	    }

	    public static void waitForUrlContains(String partialUrl) {
	        getWait().until(ExpectedConditions.urlContains(partialUrl));
	    }

	    public static void waitForAddressAutoFill(
	            WebElement street, WebElement city, WebElement state) {

	        getWait().until(new ExpectedCondition<Boolean>() {

	            @Override
	            public Boolean apply(WebDriver driver) {

	                String streetValue = street.getAttribute("value");
	                String cityValue = city.getAttribute("value");
	                String stateValue = state.getAttribute("value");

	                return streetValue != null && !streetValue.trim().isEmpty()
	                    && cityValue != null && !cityValue.trim().isEmpty()
	                    && stateValue != null && !stateValue.trim().isEmpty();
	            }
	        });
	    }

	    public static void autoWait(WebElement element) {

	        getWait().until(ExpectedConditions.visibilityOf(element));
	        getWait().until(ExpectedConditions.elementToBeClickable(element));
	    }
	    
	    public static void waitForElements(By locator)
	    {
	    	getWait().until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
	    }
	
	/*
	 * public static WebDriverWait wait;
	 * 
	 * static { wait=new WebDriverWait(Keyword.driver,Duration.ofSeconds(60));
	 * wait.pollingEvery(Duration.ofMillis(500));
	 * wait.ignoring(NoSuchElementException.class);
	 * 
	 * }
	 * 
	 * 
	 * 
	 * public static void presenceOfElement(By element) {
	 * wait.until(ExpectedConditions.presenceOfElementLocated(element));
	 * 
	 * }
	 * 
	 * public static void visibilityOfElement(WebElement element) {
	 * wait.until(ExpectedConditions.visibilityOf(element)); }
	 * 
	 * public static void elementToBeClickable(By element) {
	 * wait.until(ExpectedConditions.elementToBeClickable(element)); }
	 * 
	 * public static void visibilityOfElement(By element) {
	 * wait.until(ExpectedConditions.visibilityOfElementLocated(element)); }
	 * 
	 * public static void elementToBeClickable(WebElement element) {
	 * wait.until(ExpectedConditions.elementToBeClickable(element)); }
	 * 
	 * public static void waitForUrlContains(String partialUrl) {
	 * wait.until(ExpectedConditions.urlContains(partialUrl)); }
	 * 
	 * public static void waitForAddressAutoFill( WebElement street, WebElement
	 * city, WebElement state) {
	 * 
	 * wait.until(new ExpectedCondition<Boolean>() {
	 * 
	 * @Override public Boolean apply(WebDriver driver) {
	 * 
	 * String streetValue = street.getAttribute("value"); String cityValue =
	 * city.getAttribute("value"); String stateValue = state.getAttribute("value");
	 * 
	 * return streetValue != null && !streetValue.trim().isEmpty() && cityValue !=
	 * null && !cityValue.trim().isEmpty() && stateValue != null &&
	 * !stateValue.trim().isEmpty(); } });
	 * 
	 * }
	 * 
	 * 
	 * public static void autoWait(WebElement element) {
	 * wait.until(ExpectedConditions.elementToBeClickable(element));
	 * wait.until(ExpectedConditions.visibilityOf(element));
	 * 
	 * }
	 */
}
