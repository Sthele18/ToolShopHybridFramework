package com.ToolShopHybridFramework.utils;

import com.github.javafaker.Faker;

public class TestData {

	public static Faker faker=new Faker(); 
	public static String randommailID=faker.internet().emailAddress();
	  
	  public static String password1="Siddhi@1194";
	  
	  public static String updatedpassword="Siddhi@119411";
	  
	  public static String randommsg50Char=faker.lorem().characters(50,100);
	  
	  public static String invalidPassword=faker.name().firstName();
	  
	  public static String randomName=faker.name().firstName();
	 
		/*
		 * public static String getRandomEmail() { return
		 * faker.internet().emailAddress(); }
		 */
	  
	  public static String email;
	  public static String password;

	  public static void generateCredentials() {

	        email = faker.internet().emailAddress();
	        password = "Siddhi@1194";
	    }
}
 
