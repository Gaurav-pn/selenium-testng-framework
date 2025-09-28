package rahulshettyacademy.AbstractComponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.OrderPage;

public class AbstractComponents {

	
	/*switching child windows,switching to frames,javascript executor,alert handling  and waiting for element to be
	located all this will be reusable in many times in selenium test*/

	WebDriver driver;
	
	public AbstractComponents(WebDriver driver) {
		// TODO Auto-generated constructor stub
	
	this.driver=driver;
	PageFactory.initElements(driver,this);
	
	}
	
	@FindBy(css="[routerlink*='cart']")
	WebElement cartHeader;
	

	@FindBy(css="[routerlink*='myorders']")
	WebElement orderHeader;

	//waiting for element to be located 
	public void waitForElementToAppear(By findBy)           //one method takes only By locator
	{
	    
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));     //this method takes by locator    
	  wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));          //findBy will come from page object class which element you want to wait 
	}
	
	
	public void waitForWebElementToAppear(WebElement findBy)
	{
	    
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));         
	  wait.until(ExpectedConditions.visibilityOf(findBy));          //findBy will come from page object class which element you want to wait 
	}
	
	
	
	

   public void waitForElementToDisappear(WebElement ele) throws InterruptedException
   {
		
	   Thread.sleep(1000);                                        //because selenium is waiting other loaders should get invisible which is happening in backend 
	   WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
	    wait.until(ExpectedConditions.invisibilityOf(ele));
	   
   }

   
   public CartPage goToCartPage()
   {
	   cartHeader.click();
	   CartPage cartpage =new CartPage(driver);
      return cartpage;
   }
   
   public OrderPage goToOrdersPage()
   {
	   orderHeader.click();
	   OrderPage  OrderPage=new OrderPage(driver);
      return OrderPage;
   }



}
