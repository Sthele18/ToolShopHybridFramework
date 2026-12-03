package com.ToolShopHybridFramework.exceptions;

public class NosuchLocatorException extends Exception {

	public String locator;
	public NosuchLocatorException(String loactor)
	{
		this.locator=loactor;
	}
	
	@Override
	public String getMessage() {
		// TODO Auto-generated method stub
		return "Invalid locator selection"+locator;
	}
	
	
	
	
}
