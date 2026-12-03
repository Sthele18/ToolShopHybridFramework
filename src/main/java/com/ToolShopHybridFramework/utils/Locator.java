

package com.ToolShopHybridFramework.utils;

import org.openqa.selenium.By;

public interface Locator {
	
	String signInlink="xpath>>//a[text()='Sign in']";
	String registerlink="xpath>>//a[text()='Register your account']";
	String firstnametxtbox="id>>first_name";
	String lastnametxtbox="id>>last_name";
	String date="id>>dob";
	String country="id>>country";
	String pastalcode="id>>postal_code";
	String housenumber="id>>house_number";
	String street ="id>>street";
	String city="id>>city";
	String state="id>>state";
	String phone="id>>phone";
	String email="id>>email";
	String password="id>>password";
	String registrationbtn="xpath>>//button[@type=\"submit\"]";
	
	
	String emailaddresstxtbxlogin="id>>email";
	String passwordtxtbxlogin="xpath>>//input[@placeholder=\"Your password\"]";
	
	String loginbtn="xpath>>//input[@data-test=\"login-submit\"]";
	
	//forgot password
	
	String profilebtn="xpath>>//a[@data-test=\"nav-profile\"]/child::fa-icon";
	String currentPasswordtxtBx="xpath>>//input[@formcontrolname=\"current_password\"]";
	String newPassword="xpath>>//input[@id=\"new-password\"]";
	String confirmNewPassword="xpath>>//input[@id=\"new-password-confirm\"]";
	String changePasswordbtn="xpath>>//button[text()='Change Password ']";
	
	
	 //add to cart
	String categories="xpath>>//button[text()=' Categories ']";
	String handToolsopt="xpath>>//a[text()='Hand Tools']";
	String productImg="xpath>>//h5[text()=' Bolt Cutters ']";
	String addToCartbtn="xpath>>//button[text()='Add to cart ']";
	
	String addToCartSVGimgICON="xpath>>//span[@id=\"lblCartCount\"]";
	
	//String addToCartSVGimgICON="//*[local-name()='svg' and @data-icon=\"cart-shopping\"]/ancestor::li[@class=\"nav-item\"]";
	String verifyProductAdded="xpath>>//span[@class=\"product-title\"]";
	
	
	//proceed to checkout-payment
	
	String proceedToCheckoutPage1="xpath>>//button[text()='Proceed to checkout']";
	
	String proceedToCheckoutPage2="xpath>>//button[@data-test=\"proceed-2\"]";
	
	String proceedToCheckoutPage3="xpath>>//button[@data-test=\"proceed-3\"]";
	
	String checkPaymentbtn="xpath>>//button[text()=' Check payment ']";
	
	String choosePaymentMethod="id>>payment-method";
	
	String paymentSuccessfultxt="xpath>>//div[text()='Payment was successful']";
	
	String confirmBtn="xpath>>//button[text()=' Confirm ']";
	
	String ThanksConfirmatuonMSG="id>>order-confirmation";
	
	
	//Verify InvoiceOfProductPurchased
	
	String invoiceBtnFromDerpDown="xpath>>//a[@routerlink='/account/invoices']";
	
	String invoiceDetails="xpath>>//a[text()='Details']";
	
	String validatePaymentMethodHeader="xpath>>//h3[text()='Payment Information']";
	
	
	//Add to favourite
	String addTofavYellowBtn="id>>btn-add-to-favorites";
	
	String profileDropdownBtn="xpath>>//button[@id=\"menu\"]";
	
	String myFavourtitesBtn="xpath>>//a[@data-test=\"nav-my-favorites\"]";
	
	String productAddedtoFav="xpath>>//h5[text()=' Bolt Cutters ']";
	
	String pageHeadingFavourites="xpath>>//h1[text()='Favorites']";
	
	//contact form
	
	String contactLink="xpath>>//a[@routerlink=\"/contact\"]";
	
    String subjectDrpDown="xpath>>//select[@id=\"subject\"]";
	
	String messageToGive50Char="xpath>>//textarea[@id=\"message\"]";
	
	String sendBtnn="xpath>>//input[@value=\"Send\"]";
	
	String contactHeading="xpath>>//h3[text()='Contact']";
	
	
	//My messages
	
	String myMessagesBtn="xpath>>//a[text()='My messages']";
	
	String myMessagesDetailsbtn="xpath>>//a[text()='Details']";
	
	String msgToCompare="xpath>>//p[@class=\"card-text\"]";
	
}
