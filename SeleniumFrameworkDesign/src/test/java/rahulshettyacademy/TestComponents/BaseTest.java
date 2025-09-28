package rahulshettyacademy.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.util.Properties;

import io.github.bonigarcia.wdm.WebDriverManager;
import rahulshettyacademy.pageobjects.LandingPage;

public class BaseTest {


public WebDriver driver;	                                //declaring driver globally ..that means whatever driver object created that we are assigning to global variable this driver variable have access to everywhere inside class 
	
public LandingPage landingpage;                            //once you create object you can activate variable here putting public so that other classes can asses it 

public WebDriver initializeDriver() throws IOException
{
	
	//Properties class
	
	Properties prop=new Properties();
	FileInputStream fis=new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\java\\rahulshettyacademy\\resources\\Globaldata.properties");
	prop.load(fis);                            //your properties object reading your file 
	
	
	String browserName=prop.getProperty("browser");  //
	
	if(browserName.equalsIgnoreCase("chrome"))          //browsername is equals to chrome then use chrome logic to invoke your browser
	{
	WebDriverManager.chromedriver().setup();  //from this step chrome driver will be download to your system with capatible to your browser version
	  driver = new ChromeDriver();
	 
	}
	else if(browserName.equalsIgnoreCase("firefox"))
	{
		//firefox
	}
	else if(browserName.equalsIgnoreCase("edge"))
	{
		//Edge
		System.setProperty("webdriver.edge.driver", "edge.exe");
		 driver = new EdgeDriver();
	}
	
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  driver.manage().window().maximize();
      return driver;                           
}


public String getScreenshot(String testCaseName,WebDriver driver) throws IOException
{
   TakesScreenshot ts	=(TakesScreenshot)driver;   //giving life to driver we can handle from listener just passing an argument assuming driver is comming from listener
   File source=ts.getScreenshotAs(OutputType.FILE); 
   File file=new File(System.getProperty("user.dir")+"//reports//"+testCaseName + ".png");
   FileUtils.copyFile(source, file);
   return System.getProperty("user.dir")+"//reports//"+testCaseName + ".png";


}








/*we will create one method launchApplication reason is if you are 100 test cases also 	if you are working on this ecommeerce app
all the test cases first step they want to do they want to create browser driver all the thinng and land on landing page */



@BeforeMethod (alwaysRun=true)           //expecting groupname   //If you give BeforeMethod whenever it tries to execute any test method first it will check for before method before running method it not only check for local will also check for parent class 

public LandingPage launchApplication() throws IOException
{
      driver=initializeDriver();                       //first thing i need is driver so initialize driver so this method decide driver got life this method preparing driver for us
      landingpage=new LandingPage(driver);      //created object based on Class name i.e Landinpage so you can call the method present inside the class
	  
	  landingpage.goTo();
      return landingpage;                               //to use landing page object you have to return landing page so that you can catch in your test case 
}


@AfterMethod(alwaysRun=true)
public void teardown()
{
	driver.close();
}




}
