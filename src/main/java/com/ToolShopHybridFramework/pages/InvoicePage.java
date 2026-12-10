package com.ToolShopHybridFramework.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import com.ToolShopHybridFramework.base.DriverManager;
import com.ToolShopHybridFramework.base.Keyword;
import com.ToolShopHybridFramework.utils.WaitFor;

public class InvoicePage {

	
	 public InvoicePage() {
	        PageFactory.initElements(DriverManager.getDriver(), this);
	    }
	
	
	
	@FindBy(css ="a.btn.btn-sm.btn-primary.mr-1")
	WebElement detailsBtn;
	
	@FindBy(css ="input#invoice_number")
	WebElement invoiceNumber;
	

	 public void clickdetailsBtn() {

	        WaitFor.visibilityOfElement(detailsBtn);
	        WaitFor.elementToBeClickable(detailsBtn);
	        Keyword.onclick(detailsBtn);
	    }
	
	 
	  public String getInvoiceNumberFromInvoicePage() {

		    WaitFor.visibilityOfElement(invoiceNumber);

		    return invoiceNumber.getAttribute("value");
		}
	
	  
	  public void verifyInvoiceNumber() {
            
		  String expectedInvoiceNumber=HandToolProductPurchasePage.generatedInvoiceNumber;

		    String actualInvoiceNumber = getInvoiceNumberFromInvoicePage();
		    Assert.assertEquals(
		            actualInvoiceNumber,
		            expectedInvoiceNumber,
		            "Invoice number mismatch!"
		    );
		}
	  
}
