package com.ToolShopHybridFramework.stepdefinitions;

import java.util.List;

import org.testng.Assert;

import com.ToolShopHybridFramework.pages.CategoriesPage;
import com.ToolShopHybridFramework.utils.WaitFor;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CategoriesSteps {

	  CategoriesPage categoriesPage=new CategoriesPage();
	  
	  
	  @When("the user clicks on the Categories button")
	    public void userClicksOnCategoriesButton() 
	    {
		 
	        categoriesPage.clickcategoriesdrpIcon();
	    }
	  
	  

	  @Then("the Categories dropdown should be displayed")
	    public void the_categories_dropdown_should_be_displayed() {

	        Assert.assertTrue(categoriesPage.isCategoriesDropdownDisplayed(),"Categories dropdown is not displayed");
	    }

	  
	  @Then("all product category options should be visible")
	    public void all_product_category_options_should_be_visible(DataTable dataTable) {

	        List<String> expectedCategories =dataTable.asList(String.class);

	        categoriesPage.verifyCategoryOptionsDisplayed(expectedCategories);
	        
	    }
	    
	  
	  @When("the user selects Hand Tools category")
	  public void selectHandToolsCategory() {
	      categoriesPage.clickhandToolsdrpbtn();
	  }

	  @Then("all products should be displayed in Hand Tools category")
	  public void verifyHandToolsProducts() {
	      categoriesPage.verifyHandToolProductsDisplayed();
	  }
	  
	  @And("user waits for category page")
	  public void verifycategoryPage() {
		  WaitFor.waitForUrlContains("/account");
	  }
	    
}
