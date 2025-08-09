package tests;

import base.DriverManager;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.testng.ITestResult;
import org.testng.annotations.*;
import reports.ExtentManager;
import java.lang.reflect.Method;

public class BaseTest {
    
    protected static ExtentReports extent;
    protected static ExtentTest test;
    
    @BeforeSuite
    public void setupReport() {
        extent = ExtentManager.getInstance();
    }
    
    @BeforeMethod
    public void setUp(Method method) {
        DriverManager.launchBrowser("chrome");
        DriverManager.getDriver().get("https://demo.guru99.com/test/newtours/");
        test = extent.createTest(method.getName());
    }
    
    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            test.log(Status.FAIL, "Test Failed: " + result.getThrowable());
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            test.log(Status.PASS, "Test Passed");
        } else {
            test.log(Status.SKIP, "Test Skipped");
        }
        
        DriverManager.quitBrowser();
    }
    
    @AfterSuite
    public void flushReport() {
        extent.flush();
    }
}