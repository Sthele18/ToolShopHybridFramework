package com.ToolShopHybridFramework.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ToolShopHybridFramework.base.DriverManager;
import com.ToolShopHybridFramework.base.Keyword;
import com.ToolShopHybridFramework.utils.TestData;
import com.ToolShopHybridFramework.utils.WaitFor;

public class RegistrationPage {
	
	
	/*
	 * public static Faker faker=new Faker(); public static String
	 * randommailID=faker.internet().emailAddress();
	 * 
	 * 
	 * 
	 * 
	 * public static String password1="Siddhi@1194";
	 * 
	 * public static String updatedpassword="Siddhi@119411";
	 * 
	 * public static String randommsg50Char=faker.lorem().characters(50,100);
	 */
	
	String ThanksMsg="Thanks for your order! Your invoice number is INV-2026000104.";
	
	// @FindBy(xpath = "//a[text()='Sign in']")
	// WebElement signInLink;
	
	
     @FindBy(css = "a[routerlink=\"/auth/login\"]")
	 WebElement signInLink;

	//@FindBy(xpath = "//a[text()='Register your account']")
	//WebElement registerLink;
	
	@FindBy(css = "a[routerlink='/auth/register']")
	WebElement registerLink;

	//@FindBy(id ="first_name")
	//WebElement firstNameTxtbx;
	
	@FindBy(css ="#first_name")
	WebElement firstNameTxtbx;
	

	//@FindBy(id ="last_name")
	//WebElement lastNameTxtbx;
	
	@FindBy(css ="#last_name")
	WebElement lastNameTxtbx;

	//@FindBy(id ="dob")
	//WebElement datetxtbx;
	
	@FindBy(css="#dob")
	WebElement datetxtbx;

	//@FindBy(id ="country")
	//WebElement countrydrp;
	
	@FindBy(css="#country")
	WebElement countrydrp;

	//@FindBy(id ="postal_code")
	//WebElement postalCodetxtbx;

	@FindBy(css ="#postal_code")
	WebElement postalCodetxtbx;
	
	//@FindBy(id ="house_number")
	//WebElement houseNumbertxtbx;
	
	
	@FindBy(css ="#house_number")
	WebElement houseNumbertxtbx;

	//@FindBy(id ="street")
	//WebElement streettxtbx;
	
	@FindBy(css ="#street")
	WebElement streettxtbx;

	
	//@FindBy(id ="city")
	//WebElement  citytxtbx;
	
	@FindBy(css ="#city")
	WebElement  citytxtbx;

	//@FindBy(id ="state")
	//WebElement stateDrp;
	
	@FindBy(css ="#state")
	WebElement stateDrp;
	

	//@FindBy(id ="phone")
	//WebElement phonetxtbx;
	
	@FindBy(css ="#phone")
	WebElement phonetxtbx;

	//@FindBy(id ="email")
	//WebElement emailtxtbx;
	
	@FindBy(css ="#email")
	WebElement emailtxtbx;
	

	//@FindBy(id ="password")
	//WebElement passwordtxtbx;
	
	@FindBy(css ="#password")
	WebElement passwordtxtbx;

	//@FindBy(xpath ="//button[@type='submit']")
	//WebElement registrationBtn;
	
	@FindBy(css =".btnSubmit")
	WebElement registrationBtn;
	
	@FindBy(css="div#first_name-error>div")
	WebElement firstname_ErrorMessage;
	
	
	@FindBy(css="div#last_name-error>div")
	WebElement lastname_ErrorMessage;
	
	
	@FindBy(css="div#dob-error>div:nth-child(2)")
	WebElement dateOfBirth_ErrorMessage;
	
	
	@FindBy(css="div#phone-error>div")
	WebElement phoneNo_ErrorMessage;
	
	
	@FindBy(css="div#email-error>div")
	WebElement emailId_ErrorMessage;
	

	@FindBy(css="div#password-error>div:nth-child(1)")
	WebElement password_ErrorMessage;
	
	@FindBy(css="div#email-error>div")
	WebElement invalidEmail_ErrorMessage;
	
	
	@FindBy(css="div#country-error>div")
	WebElement country_ErrorMessage;
	
	public RegistrationPage()
	{
		PageFactory.initElements(DriverManager.getDriver(),this);
	}
	

	public void clickOnsignInLink() 
	{
		WaitFor.visibilityOfElement(signInLink);
		WaitFor.elementToBeClickable(signInLink);
		
		Keyword.onclick(signInLink);
		WaitFor.elementToBeClickable(registerLink);
	}
	
	
	public void clickOnRegistrationlink() 
	{
		WaitFor.visibilityOfElement(registerLink);
		WaitFor.elementToBeClickable(registerLink);
		
		
		Keyword.onclick(registerLink);
	}
	
	public void entervalidFirstname() 
	{
		WaitFor.visibilityOfElement(firstNameTxtbx);
		Keyword.enterText(firstNameTxtbx,"Siddhi");
	}
	
	
	public void entervalidLasttname() 
	{
		WaitFor.visibilityOfElement(lastNameTxtbx);
		Keyword.enterText(lastNameTxtbx,"Thele");
	}
	
	
	public void entervalidDateOfBirth() 
	{
		WaitFor.visibilityOfElement(datetxtbx);
		Keyword.enterText(datetxtbx,"2000-04-04");
	}
	
	public void selectCountryfromdrp()
	{
		WaitFor.visibilityOfElement(countrydrp);
		Keyword.selectdropdownele(countrydrp,2);
	}
	
	
	public void entervalidPostalCode() 
	{
		WaitFor.visibilityOfElement(postalCodetxtbx);
		Keyword.enterText(postalCodetxtbx,"200404");
		WaitFor.visibilityOfElement(houseNumbertxtbx);
	}
	
	public void entervalidHouseNumber() 
	{
		WaitFor.visibilityOfElement(houseNumbertxtbx);
		Keyword.enterText(houseNumbertxtbx,"43");
		WaitFor.waitForAddressAutoFill(
		        streettxtbx,
		        citytxtbx,
		        stateDrp );
		WaitFor.visibilityOfElement(phonetxtbx);
		
	}
	
	
	
	public void entervalidPhoneNumber() 
	{
		WaitFor.visibilityOfElement(phonetxtbx);
		Keyword.enterText(phonetxtbx,"4362612218");
	}
	
	
	public void entervalidEmailAddress() 
	{
		WaitFor.visibilityOfElement(emailtxtbx);
		
		Keyword.enterText(emailtxtbx,TestData.randommailID);
		  //Keyword.enterText(emailtxtbx, TestData.getRandomEmail());
	}
	
	public void entervalidEmailAddress2() 
	{
		WaitFor.visibilityOfElement(emailtxtbx);
		
		Keyword.enterText(emailtxtbx,TestData.randomName+"Siddhi@gmail.com");
		  
	}
	
	public void entervalidEmailAddress3() 
	{
		WaitFor.visibilityOfElement(emailtxtbx);
		
		Keyword.enterText(emailtxtbx,TestData.randomName+"123@gmail.com");
		
	}
	
	  public void enterInvalidEmailAddress() 
	  {
	  WaitFor.visibilityOfElement(emailtxtbx);
	  Keyword.enterText(emailtxtbx,TestData.randommsg50Char); 
	  }
	 
	
	
	public void entervalidPassword() 
	{
		WaitFor.visibilityOfElement(passwordtxtbx);
		Keyword.enterText(passwordtxtbx,TestData.password1);
	}
	
	
	public void clickOnregistrationBtn() 
	{
		  
	    //LoginPage loginpage=new LoginPage();
		WaitFor.visibilityOfElement(registrationBtn);
		WaitFor.elementToBeClickable(registrationBtn);
		Keyword.onclick(registrationBtn);
		
		//WaitFor.waitForUrlContains("auth/login");
		
	}
	public void registerNewUser() {

	    entervalidFirstname();
	    entervalidLasttname();
	    entervalidDateOfBirth();
	    selectCountryfromdrp();
	    entervalidPostalCode();
	    entervalidHouseNumber();
	    entervalidPhoneNumber();
	    entervalidEmailAddress();
	    entervalidPassword();

	    clickOnregistrationBtn();
	}
	
	public String getFirstnameErrorMessage() {

	    WaitFor.visibilityOfElement(firstname_ErrorMessage);
	    return Keyword.getTextfromElement(firstname_ErrorMessage);
	}

	public String getLastnameErrorMessage() {

	    WaitFor.visibilityOfElement(lastname_ErrorMessage);
	    return Keyword.getTextfromElement(lastname_ErrorMessage);
	}

	public String getDateOfBirthErrorMessage() {

	    WaitFor.visibilityOfElement(dateOfBirth_ErrorMessage);
	    return Keyword.getTextfromElement(dateOfBirth_ErrorMessage);
	}

	public String getPhoneNoErrorMessage() {

	    WaitFor.visibilityOfElement(phoneNo_ErrorMessage);
	    return Keyword.getTextfromElement(phoneNo_ErrorMessage);
	}

	public String getEmailIdErrorMessage() {

	    WaitFor.visibilityOfElement(emailId_ErrorMessage);
	    return Keyword.getTextfromElement(emailId_ErrorMessage);
	}
	public String getPassworddErrorMessage() {

	    WaitFor.visibilityOfElement(password_ErrorMessage);
	    return Keyword.getTextfromElement(password_ErrorMessage);
	}
	public String getInvalidEmaildErrorMessage() {

	    WaitFor.visibilityOfElement(invalidEmail_ErrorMessage);
	    return Keyword.getTextfromElement(invalidEmail_ErrorMessage);
	}
	
	public String getCountryErrorMessage() {

	    WaitFor.visibilityOfElement(country_ErrorMessage);
	    return Keyword.getTextfromElement(country_ErrorMessage);
	}
	
}
