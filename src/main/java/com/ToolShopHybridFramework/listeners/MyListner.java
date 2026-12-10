package com.ToolShopHybridFramework.listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;

import com.ToolShopHybridFramework.base.DriverManager;
import com.assertthat.selenium_shutterbug.core.Capture;
import com.assertthat.selenium_shutterbug.core.Shutterbug;

public class MyListner implements ITestListener 
{
	
	@Override
	public void onTestFailure(ITestResult result) {
		
		Shutterbug.shootPage(DriverManager.getDriver(), Capture.FULL).save();
	}

}
