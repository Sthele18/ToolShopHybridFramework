package com.ToolShopHybridFramework.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ToolShopHybridFramework.base.DriverManager;
import com.ToolShopHybridFramework.base.Keyword;
import com.ToolShopHybridFramework.utils.WaitFor;

public class MyAccountPage {
	
   
	 public MyAccountPage() {
	        PageFactory.initElements(DriverManager.getDriver(), this);
	    }
	
	
	//Drop Down Menu Buttons
	@FindBy(xpath = "//button[@id=\"menu\"]")
	WebElement myProfileIcon;
	
	@FindBy(xpath = "//a[@data-test='nav-profile']/child::fa-icon")
	WebElement myprofiledrpbtn;
	

	@FindBy(xpath = "//a[@data-test=\"nav-my-favorites\"]")
	WebElement myFavourtitesdrpBtn;

	
	@FindBy(xpath = "//a[@routerlink='/account/invoices']")
	WebElement invoicedrpBtn;
	
	
	@FindBy(xpath ="//a[text()='My messages']")
	WebElement myMessagesdrpBtn;
	
	
	
	  // Click Profile button
	    public void clickOnMyProfileIcon() {

	        WaitFor.visibilityOfElement(myProfileIcon);
	        WaitFor.elementToBeClickable(myProfileIcon);
	        Keyword.onclick(myProfileIcon);
	    }

	    public void clickmyprofiledrpbtn() {

	        WaitFor.visibilityOfElement(myprofiledrpbtn);
	        WaitFor.elementToBeClickable(myprofiledrpbtn);
	        Keyword.onclick(myprofiledrpbtn);
	    }
	    
	    public void clickmyFavourtitesdrpBtn() {

	        WaitFor.visibilityOfElement(myFavourtitesdrpBtn);
	        WaitFor.elementToBeClickable(myFavourtitesdrpBtn);
	        Keyword.onclick(myFavourtitesdrpBtn);
	    }
	
	    public void clickInvoicedrpBtn() {

	        WaitFor.visibilityOfElement(invoicedrpBtn);
	        WaitFor.elementToBeClickable(invoicedrpBtn);
	        Keyword.onclick(invoicedrpBtn);
	    }
	    
	    public void clickmyMessagesdrpBtnn() {

	        WaitFor.visibilityOfElement(myMessagesdrpBtn);
	        WaitFor.elementToBeClickable(myMessagesdrpBtn);
	        Keyword.onclick(myMessagesdrpBtn);
	    }
	
          
}
