package com.ToolShopHybridFramework.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ToolShopHybridFramework.base.DriverManager;
import com.ToolShopHybridFramework.base.Keyword;
import com.ToolShopHybridFramework.utils.WaitFor;

public class MyFavoritesPage {

	public MyFavoritesPage() {
        PageFactory.initElements(DriverManager.getDriver(), this);
    }
	
	
	@FindBy(xpath = "//a[text()='My messages']")
	WebElement myMessagesBtn;
	
	
	public void clickmyMessagesBtn() {

        WaitFor.elementToBeClickable(myMessagesBtn);
        Keyword.onclick(myMessagesBtn);
       
    }

}
