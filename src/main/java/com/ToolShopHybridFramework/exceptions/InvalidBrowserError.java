package com.ToolShopHybridFramework.exceptions;

public class InvalidBrowserError extends Error{
	
	String browsername;
	
	public InvalidBrowserError(String browsername)
	{
		this.browsername=browsername;
	}

	@Override
	public String getMessage() {
		
		return "Invalid browser Selection"+browsername;
	}
}
