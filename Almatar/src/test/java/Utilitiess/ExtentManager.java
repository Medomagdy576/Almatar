package Utilitiess;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {

    public static ExtentReports extent;
    public static ExtentTest test;

    public static void initReport(){
        if (extent == null){
            String reportPath = System.getProperty("user.dir")+"/Reports/extentReports.html";

            ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);

            spark.config().setTheme(Theme.DARK);
            spark.config().setDocumentTitle("Automation Report");
            spark.config().setReportName("Regression name");

            extent = new ExtentReports();
            extent.attachReporter(spark);

            extent.setSystemInfo("Tester" ,"Mohammed");
            extent.setSystemInfo("ENV" , "QA");
            extent.setSystemInfo("Browser","Chrome");
        }

    }

    public static void createTest(String testName){
        test = extent.createTest(testName);
    }

    public static ExtentTest getTest(){
        return test;
    }
    public static void flushReport(){
        if (extent != null){
            extent.flush();
        }
    }






}
