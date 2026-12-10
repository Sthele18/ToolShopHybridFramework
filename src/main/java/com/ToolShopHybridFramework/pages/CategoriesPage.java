package com.ToolShopHybridFramework.pages;


import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import com.ToolShopHybridFramework.base.DriverManager;
import com.ToolShopHybridFramework.base.Keyword;
import com.ToolShopHybridFramework.utils.WaitFor;

public class CategoriesPage {
	
	public CategoriesPage() 
	{
        PageFactory.initElements(DriverManager.getDriver(), this);
    }
	
	
	
	//@FindBy(xpath = "//button[text()=' Categories ']")
	//WebElement categoriesdrpIcon;
	
    @FindBy(css = "button[data-test='nav-categories']")
	WebElement categoriesdrpIcon;
	
	//@FindBy(xpath = "//a[text()='Hand Tools']")
	//WebElement handToolsdrpbtn;
	
	@FindBy(css = "a[routerlink='/category/hand-tools']")
	WebElement handToolsdrpbtn;
	
	
	//@FindBy(xpath = "//a[text()='Power Tools']")
	//WebElement powerToolsdrpbtn;
	
	@FindBy(css = "a[routerlink='/category/power-tools']")
	WebElement powerToolsdrpbtn;
	
	//@FindBy(xpath = "//a[text()='Other']")
	//WebElement otherdrpbtn;
	
	@FindBy(css = "a[routerlink='/category/other']")
	WebElement otherdrpbtn;
	
	//@FindBy(xpath = "//a[text()='Special Tools']")
	//WebElement specialToolsdrpbtn;
	
	@FindBy(css = "a[routerlink='/category/special-tools']")
	WebElement specialToolsdrpbtn;
	
	//@FindBy(xpath = "//a[text()='Rentals']")
	//WebElement rentalsdrpbtn;
	
	@FindBy(css = "a[routerlink='/rentals']")
	WebElement rentalsdrpbtn;
	
	
	

  
   @FindBy(css = ".card")
   List<WebElement> productCards;

   @FindBy(css ="h5.card-title")
   List<WebElement> productTitles;

 
   @FindBy(xpath = "//ul[@class='dropdown-menu show']//a")
   List<WebElement> allDropDownmenus;
   
   
   // Verify dropdown options are displayed
   public boolean isCategoriesDropdownDisplayed() {

       for (WebElement option : allDropDownmenus) {

           if (option.isDisplayed()) {
               return true;
           }
       }

       return false;
   }
   
   // Get all visible category options
   public List<String> getDisplayedCategoryOptions() {

       List<String> categories = new ArrayList<>();

       for (WebElement option : allDropDownmenus) {

           if (option.isDisplayed())
           {
        	   categories.add(option.getText().trim());
           }
       }

       return categories;
   }


   // Verify expected categories
   public void verifyCategoryOptionsDisplayed(List<String> expectedCategories) 
   {

       List<String> actualCategories =getDisplayedCategoryOptions();
               

    Assert.assertTrue(actualCategories.containsAll(expectedCategories),
    		                           "Expected: " + expectedCategories + 
    		                           " but found: " + actualCategories);
               
   }
	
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

	  public void verifyHandToolProductsDisplayed() {
		 
		  
		  WaitFor.waitForUrlContains("/category/hand-tools");

		   WaitFor.waitForElements(By.cssSelector("h5.card-title"));
		  
		 
		  
		    Assert.assertTrue(
		        productTitles.size() > 0,
		        "No products displayed in Hand Tools category"
		    );
		    
		    
		    for (WebElement product : productTitles) {
		        System.out.println(product.getText());
		    }
		    
		
	  }
}
