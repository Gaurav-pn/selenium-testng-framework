package rahulshettyacademy.TestComponents;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import rahulshettyacademy.resources.ExtentReporterNG;

public class Listeners extends BaseTest implements ITestListener {

	ExtentTest test;                             //so this is what hold the entry in report
	
	//whenever any test start we have to make enetry in extent report
	
	ExtentReports extent=ExtentReporterNG.getReportObject();
	@Override
	
	public void onTestStart(ITestResult result){
		test=extent.createTest(result.getMethod().getMethodName());                   //here you have to give test case name so that it will create for that test case and tells whether it pass or fail 
		                                        //for every method automatically result variable is passed that comes from ItestListener so basically result variable holds the information about test which is going to executed 
		}
	                                  /*extent does not have any clues you just created Extentreporter thuis method i.e getReportObject all we want is extent object 
                                       now to start an entry THAT object is created here so lets return this object from the method */
	
@Override
	
	public void onTestSuccess(ITestResult result) {
		//screenshot
	test.log(Status.PASS,"TEST PASSED") ;           //By default it shows status as pass untill its fail
	}

	
	
	@Override
	
	public void onTestFailure(ITestResult result) {
		
	
		//test.log(Status.FAIL,"TEST FAILED") ;
		test.fail(result.getThrowable());
		
		try {
		driver= (WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
		
		} catch (Exception e1) {
			e1.printStackTrace();
		}
		
		
		
		
		
		
		String filepath = null;
		try {
			filepath = getScreenshot(result.getMethod().getMethodName(),driver);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}        //we should send test case name of which you are taking screenshot so that test case from the result variable you know how to pull test case name which failed 
		test.addScreenCaptureFromPath(filepath, result.getMethod().getMethodName());
		
		//screenshot
	}

	@Override
	public void onFinish(ITestContext context) {
		extent.flush();    //If entire execution of all test cases are done then this is the final method execute at last before it shows the report so here where we are smartly tells that go and flush it 
	}
	
	
	
	
	
	


}