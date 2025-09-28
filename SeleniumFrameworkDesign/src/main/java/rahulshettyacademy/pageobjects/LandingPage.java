package rahulshettyacademy.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.AbstractComponents.AbstractComponents;

public class LandingPage extends AbstractComponents {


	WebDriver driver;
	
	public LandingPage(WebDriver driver)
	{
		    
		     //INITIALIZATION
		     super(driver);
		     this.driver=driver;          
		     PageFactory.initElements(driver,this);     
		     
		                                  /*initialization  we have local variable called driver this.driver means this 
		                                  refers to current class instance variableat this time driver not really coming from standaloneTest calss so 
		                                   how to make that possible so from your test what you can do is you can create object for landing page   */
	}
	
	//WebElement userEmail=driver.findElement(By.id("userEmail"));
	
	
	                                   //Page factory   //Reduce the syntax by creating webelement
	
	@FindBy(id="userEmail")         
	WebElement userEmail;
	
	



	@FindBy(id="userPassword")         
	WebElement passwordEle;


	@FindBy(id="login")         
	WebElement submit;
	
	@FindBy(css="[class*='flyInOut']")
	WebElement errorMessage;
	
	//.ng-tns-c4-16.ng-star-inserted.ng-trigger.ng-trigger-flyInOut.ngx-toastr.toast-error

			

	              //write an action method explainning what that method does to avoid and you can push all these 3 lines of code 

    
	
	public ProductCatalogue loginApplication(String email,String password)    /*email should not be hardcoded because every test may have different
	                                                user email so this needs to be send as an argument from actual Test so whatevr email you want to send send it from your test case*/
	{
		userEmail.sendKeys(email);
		passwordEle.sendKeys(password);
		submit.click();	
		ProductCatalogue productCatalogue=new ProductCatalogue(driver);                                 
		return productCatalogue;                  //in loginapplication method returning productcatalogue object
		// If you know that this action will land you on new page that new page object creation lets do inside the method only 
		
	}
	
	public String getErrorMessage()
	{
		waitForWebElementToAppear(errorMessage);            //it waits for error message to appear befor it performs any operations 
		return errorMessage.getText();                      //you have to written string what you grab as text
	}
	
	
	
	
	
	
	public void goTo()                       //this will help go to landing page
	{
		driver.get("https://rahulshettyacademy.com/client");
	}









}
