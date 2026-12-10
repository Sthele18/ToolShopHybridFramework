package com.ToolShopHybridFramework.stepdefinitions;


import org.testng.Assert;

import com.ToolShopHybridFramework.pages.CategoriesPage;
import com.ToolShopHybridFramework.pages.HandToolProductPurchasePage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HandToolsSteps {

	CategoriesPage categoriesPage = new CategoriesPage();

    HandToolProductPurchasePage handToolsPage = new HandToolProductPurchasePage();
           


    // HAND TOOLS CATEGORY NAVIGATION

   

    @When("the user selects {string} category")
    public void selectCategory(String categoryName) {

        switch (categoryName) {

        case "Hand Tools":
            categoriesPage.clickhandToolsdrpbtn();
            break;

        case "Power Tools":
            categoriesPage.clickpowerToolsdrpbtn();
            break;

        case "Other":
            categoriesPage.clickotherdrpbtn();
            break;

        case "Special Tools":
            categoriesPage.clickspecialToolsdrpbtn();
            break;

        case "Rentals":
            categoriesPage.clickrentalsdrpbtn();
            break;

        default:
            Assert.fail("Invalid category: " + categoryName);
        }
    }

    @Then("the user should be navigated to Hand Tools category page")
    public void verifyHandToolsCategoryPage() {

        categoriesPage.verifyHandToolProductsDisplayed();
    }


    // HAND TOOLS PRODUCT LISTING

    @Given("the user is on Hand Tools category page")
    public void userIsOnHandToolsCategoryPage() {

        categoriesPage.clickcategoriesdrpIcon();
        categoriesPage.clickhandToolsdrpbtn();
    }

    
    
    @Then("all available Hand Tools products should be displayed")
    public void verifyAllHandToolsProducts() {

    	handToolsPage.verifyAvailableHandToolProducts();
    }

    @Then("all Hand Tools product names should be displayed")
    public void verifyHandToolsProductNames() {

    	handToolsPage.verifyHandToolProductNames();
    }


    // ADD TO CART

    @When("the user selects a Hand Tools product")
    public void userSelectsHandToolsProduct() {

        handToolsPage.clickboltCuttersProductImg();
    }

    @When("the user adds the product to cart")
    public void userAddsProductToCart() {

        handToolsPage.clickaddToCartbtn();
    }

    @Then("the product should be added to cart")
    public void verifyProductAddedToCart() {

        handToolsPage.clickaddToCartSVGimgICON();
    }


    // CART

    @Given("the user has added a Hand Tools product to cart")
    public void userHasAddedHandToolsProductToCart() {

        handToolsPage.clickboltCuttersProductImg();
        handToolsPage.clickaddToCartbtn();
        handToolsPage.clickaddToCartSVGimgICON();
    }

    @When("the user opens the cart")
    public void userOpensCart() {

        handToolsPage.clickaddToCartSVGimgICON();
    }

    @Then("the selected Hand Tools product should be displayed in cart")
    public void the_selected_hand_tools_product_should_be_displayed_in_cart() {

        handToolsPage.verifyBoltCuttersDisplayedInCart();
    }

    // CHECKOUT

    @When("the user proceeds to checkout")
    public void userProceedsToCheckout() {

        handToolsPage.clickproceedToCheckoutPage1();
        handToolsPage.clickproceedToCheckoutPage2();
    }

    @When("the user enters checkout address details")
    public void userEntersCheckoutAddressDetails() {

        handToolsPage.addHousenumberIntxtbx();
        handToolsPage.clickproceedToCheckoutPage3();
    }
    
    


    // PAYMENT

    @When("the user selects an available payment method")
    public void userSelectsPaymentMethod() {

        handToolsPage.selectPaymentMethodDrp();
        handToolsPage.clickcheckPaymentbtn();
    }

    @When("the user confirms the order")
    public void userConfirmsOrder() {

        handToolsPage.clickconfirmBtn();
    }

    @Then("the order confirmation should be displayed")
    public void verifyOrderConfirmation() {

        handToolsPage.verifyOrderConfirmationMessage();

        System.out.println(
            "Invoice Number: " + handToolsPage.getInvoiceNumber()
        );
    }

    
}



