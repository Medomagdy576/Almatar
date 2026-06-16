package Utilitiess;

import TestCases.BaseTests;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.Date;


public class TestListener extends BaseTests implements ITestListener {

    @Override
    public void onStart(ITestContext context) {
        ExtentManager.initReport();
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentManager.createTest(result.getMethod().getMethodName());
        ExtentManager.getTest().log(Status.INFO, "Test Started: " +result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentManager.getTest().log(Status.PASS," Test Passed ");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentManager.getTest().log(Status.FAIL, " Test Failed ");
        String screenshotPath = takeScreenshot(result.getName());
        ExtentManager.getTest().addScreenCaptureFromPath(screenshotPath);
    }

    @Override
    public void onFinish(ITestContext context) {
        ExtentManager.flushReport();
    }

    public static String takeScreenshot(String testName){
        String timeStamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
        String path = System.getProperty("user.dir")+"/Screenshots/" + testName + "_" + timeStamp + ".png";

        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File dist = new File(path);

        try {
            Files.createDirectories(dist.getParentFile().toPath());
            Files.copy(src.toPath() , dist.toPath());
        }catch (IOException e){
            e.printStackTrace();
        }


        return path;
    }
}
