package tests;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;


import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

public class ExtentReportsDemo {

    protected static ExtentReports extent;
    static ThreadLocal<ExtentTest>test=new ThreadLocal<>();

    @BeforeSuite
    public void reportSetup() {
        ExtentSparkReporter sparkReporter = new ExtentSparkReporter("target/extent.html");
        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);
    }

    @AfterSuite
    public void reportTearDown() {
        extent.flush();
    }
}