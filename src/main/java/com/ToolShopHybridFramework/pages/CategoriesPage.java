package com.ToolShopHybridFramework.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ToolShopHybridFramework.base.Keyword;
import com.ToolShopHybridFramework.utils.WaitFor;

public class CategoriesPage {
	
	public CategoriesPage() 
	{
        PageFactory.initElements(Keyword.driver, this);
    }
	
	
	
	@FindBy(xpath = "//button[text()=' Categories ']")
	WebElement categoriesdrpIcon;
	
	@FindBy(xpath = "//a[text()='Hand Tools']")
	WebElement handToolsdrpbtn;
	
	@FindBy(xpath = "//a[text()='Power Tools']")
	WebElement powerToolsdrpbtn;
	
	@FindBy(xpath = "//a[text()='Other']")
	WebElement otherdrpbtn;
	
	@FindBy(xpath = "//a[text()='Special Tools']")
	WebElement specialToolsdrpbtn;
	
	@FindBy(xpath = "//a[text()='Rentals']")
	WebElement rentalsdrpbtn;
	
	  public void clickcategoriesdrpIcon() {

	        WaitFor.visibilityOfElement(categoriesdrpIcon);
	        WaitFor.elementToBeClickable(categoriesdrpIcon);
	        Keyword.onclick(categoriesdrpIcon);
	    }
	
	  public void clickhandToolsdrpbtn() {

	        WaitFor.autoWait(handToolsdrpbtn);
	        Keyword.onclick(handToolsdrpbtn);
	    }
	  
	  public void clickpowerToolsdrpbtn() {

		  WaitFor.autoWait(powerToolsdrpbtn);
	        Keyword.onclick(powerToolsdrpbtn);
	    }
	  
	  public void clickotherdrpbtn() {

		    WaitFor.autoWait(otherdrpbtn);
	        Keyword.onclick(otherdrpbtn);
	    }
	  
	  public void clickspecialToolsdrpbtn() {

		  WaitFor.autoWait(specialToolsdrpbtn);
	        Keyword.onclick(specialToolsdrpbtn);
	    }
	  
	  public void clickrentalsdrpbtn() {

		  WaitFor.autoWait(rentalsdrpbtn);
	        Keyword.onclick(rentalsdrpbtn);
	    }
}
