package rahulshettyacademy.tests;


import java.io.IOException;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.List;

import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.CheckoutPage;
import rahulshettyacademy.pageobjects.ConfirmationPage;
import rahulshettyacademy.pageobjects.OrderPage;
import rahulshettyacademy.pageobjects.ProductCatalogue;


public class StandOrderTest extends BaseTest{               //extends BaseTest so that we can inherit all the methods variables everything from  its parent test for every test extend BaseTest so you dont need to create driver everything 
	String productName="ZARA COAT 3";                       //tHIS data belogs to entire test method in class
	
	
	    @Test (dataProvider="getData",groups="purchase")                    //IMP//data you want it reaches in StandOrder Test but if you want to go indide you have to catch it somewhere //To run test individually adding groups
		public void StandOrder(HashMap<String,String> input) throws IOException, InterruptedException {
		     //above im receiving input of Hashmap from Datprovider 
		 
		   ProductCatalogue productCatalogue=landingpage.loginApplication(input.get("email"),input.get("password") ); //calling method from LandingPage class to login to application
		  List<WebElement>products= productCatalogue.getproductList();
		  Thread.sleep(2000);
		  productCatalogue.addproductToCart(input.get("product"));      //all heading of waiting toast message display and waiting loading to disappear will take care by add product to cart
		  CartPage cartpage=productCatalogue.goToCartPage();
	    
	      Boolean match=cartpage.VerifyProductDisplay(input.get("product"));           //products you want to verify that comes from test data 
	      Assert.assertTrue(match);                          // All assertion can go inside test case once you get True or false now in your test you are validating if this returns true Validations cannot go inside page object files
	      JavascriptExecutor js=(JavascriptExecutor)driver;
	      js.executeScript("window.scrollBy(0,2500)");
	      Thread.sleep(2000);
	      
	      CheckoutPage checkoutpage= cartpage.goToCheckout();
	      
	      checkoutpage.selectCountry("india");
	      js.executeScript("window.scrollBy(0,1000)");
	      Thread.sleep(1000);
	      ConfirmationPage ConfirmationPage=checkoutpage.submitOrder();
	      
	      
	      js.executeScript("window.scrollBy(0,1000)");
	      Thread.sleep(1000);
	      
	      
	      String confirmMessage= ConfirmationPage.getConfirmationMessage();
	      Assert.assertTrue(confirmMessage.equalsIgnoreCase("Thankyou for the order."));  //Comparing what i got from Test and actual result //selenium will look for text present on screen and not for HTML code
	  
	
	
	}
	    
	    //To Verify ZARA COAT 3 is displayed on orders page 
	    
	    @Test (dependsOnMethods= {"StandOrder"})
	    public void orderHistoryTest()
	    {
	    	ProductCatalogue productCatalogue=landingpage.loginApplication("gauravnikhade44@gmail.com", "Anderson@199145");
	    	OrderPage  OrderPage=productCatalogue.goToOrdersPage();   //if you go to orderspage it will written object of orderspage
	    	Assert.assertTrue(OrderPage.VerifyOrderDisplay(productName));
	    }
	    
	    
	   
	    
	    
	    
	    
	    
	
	    @DataProvider                      //If you give annotation called dataprovider testng will think that hey this method will give the data what needed for alltests in that particluar class 
	    public Object[][] getData()              //Responsible for feed the data for any test case 
	    {
	    	 
	    	
	    	HashMap<String,String> map=new HashMap<String,String>();                 //Im clearly telling my key value pair can be any data type 
	   	map.put("email","gauravnikhade44@gmail.com" );
	    	map.put("password","Anderson@199145");
	   	map.put("product","ZARA COAT 3");
	    	
	  	HashMap<String,String> map1=new HashMap<String,String>();                 
	    	map1.put("email","gauravnikhade45@gmail.com" );
	   	map1.put("password","Shardul@45631");
	    	map1.put("product","ADIDAS ORIGINAL");
	    	
	    
	    	return new Object [][]  { {map},   {map1} } ;                           //If you want to run the test with two diffrerent datasets then create ywo dimeensional array
	    }
	    
	    /*@Dataprovider
	        public Object[][]getData()
	        {
	        return new Object[][]{{"gauravnikhade44@gmail.com","Anderson@199145","ZARA COAT 3"},{"gauravnikhade45@gmail.com","Shardul@45631"}}
	        }
	    */
	}