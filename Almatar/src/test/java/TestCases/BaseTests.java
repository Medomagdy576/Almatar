package TestCases;

import com.github.javafaker.Faker;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeMethod;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class BaseTests {
    Faker fake = new Faker();
    protected static WebDriver driver;   //Lazy init  NULL
    String URL = "https://almatar.com/en/";
    WebElement login_page;
    SoftAssert soft;
    JavascriptExecutor js;




    @BeforeMethod
    public void preCondition(){


        ChromeOptions option = new ChromeOptions();
        option.addArguments("--incognito");
        option.addArguments("--disable-notifications");
        driver = new ChromeDriver(option);
        driver.manage().window().maximize();
        driver.get(URL);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        js  = (JavascriptExecutor) driver;
        soft = new SoftAssert();


    }

}
