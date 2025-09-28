package rahulshettyacademy.resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNG {
	
	
	
	public static ExtentReports getReportObject() {

	String path=System.getProperty("user.dir")+"\\reports\\index.html";    /*index.html file is that the one which have yoour extent reports i will take complete string in path 
    variable so basically path point to your project under this automatically one reports folder will be created in that file you will see index file*/

ExtentSparkReporter reporter =new ExtentSparkReporter(path);  //this will help you to create one html  report file and to do some configuration 
reporter.config().setReportName("Web Automation Results");
reporter.config().setDocumentTitle("Test Results");

ExtentReports extent=new  ExtentReports ();                            //	ExtentReports is responsible to driver all your reporting execution 
/*attach your complete report to main class because this main class extent report is responsible for to create and consolidate your test execution. 
    ExtentSparkReporter is helper class which is helping to create some configuration and that will finally reports to its main class */

extent.attachReporter(reporter);                                   //here you have to give object of ExtentSparkReporter so that main class will have knowledge about object 
extent.setSystemInfo("Tester","Gaurav Nikhade");
extent.createTest(path);                                          //to create entry in test and whatever entry show in HTML report showin 
return extent;
//using extent object we are going to create entry in each and every test in the report






	}

}
