package rahulshettyacademy.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

import rahulshettyacademy.AbstractComponents.AbstractComponents;

public class CartPage extends AbstractComponents {

	WebDriver driver;

	public CartPage(WebDriver driver) {
		// Initialization
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);

		/*
		 * initialization we have local variable called driver this.driver means this
		 * refers to current class instance variableat this time driver not really coming
		 * from standaloneTest calss so how to make that possible so from your test what
		 * you can do is you can create object for landing page
		 */
	}

	@FindBy(css = ".cartSection h3")
	List <WebElement>cartProducts;
	
	@FindBy(css = ".totalRow button")
	WebElement checkoutele;
	
	public Boolean VerifyProductDisplay(String productName)
	{
		Boolean match=cartProducts.stream().anyMatch(product->product.getText().equalsIgnoreCase(productName));
	    return match;
	}
	
	public  CheckoutPage goToCheckout()
	{
		checkoutele.click();
		CheckoutPage checkoutpage=new CheckoutPage(driver);
		return checkoutpage;
		
	}
	
	

}