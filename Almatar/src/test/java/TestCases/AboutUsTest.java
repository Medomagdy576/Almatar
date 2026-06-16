package TestCases;

import Pages.HomePage;
import Utilitiess.TestListener;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(TestListener.class)
public class AboutUsTest extends BaseTests{
    HomePage home;
    Actions actions;

    @Test
    public void AboutUs() throws InterruptedException {
        home = new HomePage(driver);
        actions = new Actions(driver);

        try {home.closeadds();}
        catch (Exception e){
            System.out.println("There is no adds");
        }
        home.acceptCookies();

        actions.moveToElement(home.gotoAboutUs());

        home.clickOnAboutUs();

        Thread.sleep(2000);
        Assert.assertEquals(driver.getCurrentUrl(),"https://almatar.com/en/about-us/");


    }
}
