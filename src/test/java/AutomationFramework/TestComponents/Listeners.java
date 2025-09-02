package AutomationFramework.TestComponents;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentReporter;

import TestData.ExtentReporters;

public class Listeners extends BaseTest implements ITestListener{
	
	 ExtentReports extent = ExtentReporters.getReportObject();
	 ExtentTest test;   // store test reference
	 ThreadLocal<ExtentTest>extentTest = new ThreadLocal(); // Making methods thread safe
	 
	 @Override
	public void onTestStart(ITestResult result) {
		test = extent.createTest(result.getMethod().getMethodName());
		extentTest.set(test); //unique testid is assigned
	}
	 
	 @Override
	public void onTestSuccess(ITestResult result) {
		test.log(Status.PASS, "TestPassed");
		extentTest.set(test);
	}
	 
	 @Override
	public void onTestFailure(ITestResult result) {
		
		 extentTest.get().fail(result.getThrowable());
		try {
	        // get instance of the test class where driver is defined
	        Object testInstance = result.getInstance();
	        driver = (WebDriver) result.getTestClass()
	                                   .getRealClass()
	                                   .getDeclaredField("driver")
	                                   .get(testInstance);
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
		String filepath = null;
		try {
			filepath = getScreenShot(result.getMethod().getMethodName(),driver);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		 extentTest.get().addScreenCaptureFromPath(filepath,result.getMethod().getMethodName());
	}
	
	@Override
	public void onFinish(ITestContext context) {
		extent.flush();   
	}

}
