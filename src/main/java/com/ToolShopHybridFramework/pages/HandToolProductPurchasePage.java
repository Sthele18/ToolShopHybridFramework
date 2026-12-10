package com.ToolShopHybridFramework.pages;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import com.ToolShopHybridFramework.base.DriverManager;
import com.ToolShopHybridFramework.base.Keyword;
import com.ToolShopHybridFramework.utils.WaitFor;

public class HandToolProductPurchasePage {
	
	 public HandToolProductPurchasePage() 
	 {
	        PageFactory.initElements(DriverManager.getDriver(), this);
	 }

	 public static String generatedInvoiceNumber;
	 
	@FindBy(xpath = "//h5[text()=' Bolt Cutters ']")
	WebElement boltCuttersProductImg;
	
	
	@FindBy(xpath ="//button[text()='Add to cart ']")
	WebElement addToCartbtn;
	
	
	@FindBy(xpath = "//span[@id=\"lblCartCount\"]")
	WebElement addToCartSVGimgICON;
	
  
	@FindBy(xpath = "//button[text()='Proceed to checkout']")
	WebElement proceedToCheckoutPage1;
	
	
	@FindBy(xpath = "//button[@data-test=\"proceed-2\"]")
	WebElement proceedToCheckoutPage2;
	
	
	@FindBy(xpath ="//input[@id=\"house_number\"]")
	WebElement Housenumbertxtbx;
	
	@FindBy(xpath ="//button[@data-test=\"proceed-3\"]")
	WebElement proceedToCheckoutPage3;
	
	@FindBy(id ="payment-method")
	WebElement choosePaymentMethodDrpbtn;
	

	@FindBy(xpath = "//button[text()=' Check payment ']")
	WebElement checkPaymentbtn;
	
	
	@FindBy(xpath = "//button[text()=' Confirm ']")
	WebElement confirmBtn;
	
	@FindBy(css = ".product-title")
	  WebElement cartProductTitle;


	@FindBy(id ="order-confirmation")
	WebElement ThanksConfirmatuonMSG;
	
	 @FindBy(css = ".card")
	   List<WebElement> productCards;
	 
	  @FindBy(css ="h5.card-title")
	   List<WebElement> productTitles;
	  
	  @FindBy(css = "span[data-test='out-of-stock']")
	  List<WebElement> outOfStockLabels;
	
	  public void clickboltCuttersProductImg() {

		  WaitFor.autoWait(boltCuttersProductImg);
	        Keyword.onclick(boltCuttersProductImg);
	    }
	  
	  
	  public void clickaddToCartbtn() {

		  WaitFor.autoWait(addToCartbtn);
	        Keyword.onclick(addToCartbtn);
	    }
	  
	  public void clickaddToCartSVGimgICON() {

		    WaitFor.autoWait(addToCartSVGimgICON);
	        Keyword.onclick(addToCartSVGimgICON);
	    }

	  public void clickproceedToCheckoutPage1() {

		  WaitFor.autoWait(proceedToCheckoutPage1);
	        Keyword.onclick(proceedToCheckoutPage1);
	    }
	  
	  public void clickproceedToCheckoutPage2() {

		  WaitFor.autoWait(proceedToCheckoutPage2);
	        Keyword.onclick(proceedToCheckoutPage2);
	        WaitFor.autoWait(Housenumbertxtbx);
	    }
	  
	  public void addHousenumberIntxtbx()
	  {
		  WaitFor.visibilityOfElement(Housenumbertxtbx);
	        
	        Keyword.enterText(Housenumbertxtbx,"43");
	  }
	  
	  public void clickproceedToCheckoutPage3() {

	        WaitFor.visibilityOfElement(proceedToCheckoutPage3);
	        WaitFor.elementToBeClickable(proceedToCheckoutPage3);
	        Keyword.onclick(proceedToCheckoutPage3);
	    }
	  
	  
	  public void selectPaymentMethodDrp()
		{
			WaitFor.visibilityOfElement(choosePaymentMethodDrpbtn);
			Keyword.selectdropdownele(choosePaymentMethodDrpbtn,2);
		}
	  
	  public void clickcheckPaymentbtn() {

	        WaitFor.visibilityOfElement(checkPaymentbtn);
	        WaitFor.elementToBeClickable(checkPaymentbtn);
	        Keyword.onclick(checkPaymentbtn);
	    }
	  
	  public void clickconfirmBtn() {

	        WaitFor.visibilityOfElement(confirmBtn);
	        WaitFor.elementToBeClickable(confirmBtn);
	        Keyword.onclick(confirmBtn);
	    }
	 
	  
	  public String getTextfromThanksConfirmatuonMSG() {

		    WaitFor.visibilityOfElement(ThanksConfirmatuonMSG);

		    return Keyword.getTextfromElement(ThanksConfirmatuonMSG);
		}
	  
	  public void verifyOrderConfirmationMessage() {

		    String actualMessage = getTextfromThanksConfirmatuonMSG();

		   // System.out.println(actualMessage);
		    Assert.assertTrue(
		        actualMessage.contains("Thanks for your order!"),
		        "Order confirmation message is incorrect. Actual message: " + actualMessage
		    );
		}
	  
		
	  
	  public String getInvoiceNumber() {

		  String actualMessage = getTextfromThanksConfirmatuonMSG();

		    Pattern pattern = Pattern.compile("INV-\\d+");
		    Matcher matcher = pattern.matcher(actualMessage);

		    Assert.assertTrue(matcher.find(), "Invoice number not found!");

		    generatedInvoiceNumber = matcher.group();

		    return generatedInvoiceNumber;
		}
	  
	  
	  public void verifyBoltCuttersDisplayedInCart() {

	      WaitFor.visibilityOfElement(cartProductTitle);

	      Assert.assertTrue(
	          cartProductTitle.getText().contains("Bolt Cutters"),
	          "Bolt Cutters is not displayed in cart"
	      );
	  }
	  
	  
		/*
		 * public void verifyAvailableHandToolProducts() {
		 * 
		 * WaitFor.waitForUrlContains("/category/hand-tools");
		 * WaitFor.waitForElements(By.cssSelector(".card"));
		 * 
		 * int availableCount = 0;
		 * 
		 * for (WebElement card : productCards) {
		 * 
		 * if (!card.getText().toLowerCase().contains("out of stock")) {
		 * availableCount++; } }
		 * 
		 * Assert.assertTrue( availableCount > 0,
		 * "No available Hand Tools products found" );
		 * 
		 * System.out.println("Available Hand Tools products: " + availableCount); }
		 */
	  
	  
	  public void verifyAvailableHandToolProducts() {

		    WaitFor.waitForUrlContains("/category/hand-tools");
		    WaitFor.waitForElements(By.cssSelector(".card"));

		    int availableCount = 0;

		    for (WebElement card : productCards) {

		        String productName = card.findElement(By.cssSelector("h5.card-title")).getText().trim();

		        List<WebElement> outOfStockLabel =card.findElements(By.cssSelector("span[data-test='out-of-stock']"));

		        if (outOfStockLabel.isEmpty()) {

		            availableCount++;
		            System.out.println("Available: " + productName);

		        } else {

		            System.out.println("Out of Stock: " + productName);
		        }
		    }

		    Assert.assertTrue(availableCount > 0,"No available Hand Tools products found");

		    System.out.println("Total available products: " + availableCount);
		    
		}
	  
	  public void verifyHandToolProductNames() {

		    WaitFor.waitForUrlContains("/category/hand-tools");
		    WaitFor.waitForElements(By.cssSelector("h5.card-title"));

		    Assert.assertTrue(
		        productTitles.size() > 0,
		        "No Hand Tools product names found"
		    );

		    for (WebElement product : productTitles) {
		        System.out.println(product.getText().trim());
		    }
		}
	  
	  
	  
}

