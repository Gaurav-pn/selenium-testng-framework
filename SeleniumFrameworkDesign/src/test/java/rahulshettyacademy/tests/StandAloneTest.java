package rahulshettyacademy.tests;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.util.List;

import io.github.bonigarcia.wdm.WebDriverManager;
import rahulshettyacademy.pageobjects.LandingPage;


public class StandAloneTest {

	public static void main(String[] args) throws InterruptedException {
		
		
		  String productName="ZARA COAT 3";
		  WebDriverManager.chromedriver().setup();  //from this step chrome driver will be download to your system with capatible to your browser version
		  WebDriver driver = new ChromeDriver();
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		  driver.manage().window().maximize();
		  driver.get("https://rahulshettyacademy.com/client");  
		  LandingPage landingpage=new LandingPage(driver); 
		  driver.findElement(By.id("userEmail")).sendKeys("gauravnikhade44@gmail.com");
		  driver.findElement(By.id("userPassword")).sendKeys("Anderson@199145");
		  driver.findElement(By.id("login")).click();
		  
		  WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));             
		  wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3"))); //this will wait untill products visible on page
		  List<WebElement>products=driver.findElements(By.cssSelector(".mb-3"));

	     WebElement prod=products.stream().filter(product->product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
	
       
            prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();  //click on Add to cart button

           
           wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));  //when toast container message displayed then we confirmed that product is added 
            
           wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
	
           Thread.sleep(2000);
           driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
           
           List <WebElement>cartproducts=driver.findElements(By.cssSelector(".cartSection h3"));
           
          boolean match=cartproducts.stream().anyMatch(cartproduct->cartproduct.getText().equalsIgnoreCase(productName)); //we just want to check here is the product name matches we dont want to return anything so it will return boolean value if any of the product matches 
          Assert.assertTrue(match);
          Thread.sleep(3000);
	      JavascriptExecutor js=(JavascriptExecutor)driver;
	      js.executeScript("window.scrollBy(0,1700)");
	      Thread.sleep(2000);
          driver.findElement(By.cssSelector(".totalRow button")).click();
	
          
          Actions a=new Actions(driver);
	      a.sendKeys(driver.findElement(By.cssSelector("[placeholder='Select Country']")),"India").build().perform();
	
	      wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
	     
	      driver.findElement(By.xpath("(//button[contains(@class,'ta-item')])[2]")).click();
	      
	      js.executeScript("window.scrollBy(0,1000)");
	      Thread.sleep(2000);
	      driver.findElement(By.cssSelector(".action__submit")).click();
	
	      String confirmMessage=driver.findElement(By.cssSelector(".hero-primary")).getText();
	      Assert.assertTrue(confirmMessage.equalsIgnoreCase("Thankyou for the order."));  //Comparing what i got from Test and actual result //selenium will look for text present on screen and not for HTML code
	      driver.close();
	
	
	}
	
	}