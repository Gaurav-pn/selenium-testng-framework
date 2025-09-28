package rahulshettyacademy.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

import rahulshettyacademy.AbstractComponents.AbstractComponents;

public class ProductCatalogue extends AbstractComponents {


	WebDriver driver;
	
	public ProductCatalogue(WebDriver driver)
	{
		//Initialization
		super(driver);
		this.driver=driver;          
		PageFactory.initElements(driver,this);
		     
		                                  /*initialization  we have local variable called driver this.driver means this 
		                                  refers to current class instance variableat this time driver not really coming from standaloneTest calss so 
		                                   how to make that possible so from your test what you can do is you can create object for landing page   */
	}
	
	//List<WebElement>products=driver.findElements(By.cssSelector(".mb-3"));
	
	
	                                   //Page factory   //Reduce the syntax by creating webelement
	
	
	//List of products in product catalogue page
	@FindBy(css=".mb-3")         
	List<WebElement> products;
        
	By ProductsBy=By.cssSelector(".mb-3");             //	Page factory is specifically for driver.findElement construction but in this case you have By elements
	By addToCart=By.cssSelector(".card-body button:last-of-type");    //for the custom you dont have any way to create page fatcory
    By toastMessage=By.cssSelector("#toast-container");
	
	
	
	public List<WebElement> getproductList()
    {
    	waitForElementToAppear(ProductsBy) ;             //wait for the products to appear and once product appear return them 
    	return products;
    }

   public WebElement getProductByName(String productName)      //products i get after getproductList method so i can replace products to getproductByName
   {
	   WebElement prod=getproductList().stream().filter(product->product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
       return prod;                                      //return product so everybody can use it 
   }
	                

   public void addproductToCart(String productName)           
   {
	  WebElement prod= getProductByName(productName);         //scope of search is in product so from getproductByName because this will give you the actual product
	  prod .findElement(addToCart).click();
	  waitForElementToAppear(toastMessage);
	  
   }
	
	





}
