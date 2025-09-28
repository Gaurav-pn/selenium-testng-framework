package rahulshettyacademy.tests;


import java.io.IOException;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.ProductCatalogue;


public class ErrorValidationsTest extends BaseTest{                 //extends BaseTest so that we can inherit all the methods variables everything from  its parent test for every test extend BaseTest so you dont need to create driver everything 

	    @Test (groups= {"ErrorHandling"})               //I want to handle all errror validation test in error handling group 
		public void LoginErrorValidation() throws IOException, InterruptedException {
		
		  String productName="ZARA COAT 3";
		 landingpage.loginApplication("gauravnikhade44@gmail.com", "Anderson@199145"); //calling method from LandingPage class to login to application
		 Assert.assertEquals("Incorrect email  password.",landingpage.getErrorMessage());       //because i write actionmethod and pagefactory web element in landing page
	    }
	    
	    
        @Test
		 public void ProductErrorValidation() throws IOException, InterruptedException {
				
			  String productName="ZARA COAT 3";
			                                   
			  ProductCatalogue productCatalogue=landingpage.loginApplication("gauravnikhade44@gmail.com", "Anderson@199145"); //calling method from LandingPage class to login to application
			  
			  
			  List<WebElement>products= productCatalogue.getproductList();
			  Thread.sleep(2000);
			  productCatalogue.addproductToCart(productName);      //all heading of waiting toast message display and waiting loading to disappear will take care by add product to cart
			  CartPage cartpage=productCatalogue.goToCartPage();
		      Boolean match=cartpage.VerifyProductDisplay("ZARA COAT 33");           //products you want to verify that comes from test data 
		      Assert.assertFalse(match);                          // All assertion can go inside test case once you get True or false now in your test you are validating if this returns true Validations cannot go inside page object files
		      JavascriptExecutor js=(JavascriptExecutor)driver;
		      js.executeScript("window.scrollBy(0,2500)");
		      Thread.sleep(2000);
		      
		    
		      
		     
	  
	
	
	}
	
	}