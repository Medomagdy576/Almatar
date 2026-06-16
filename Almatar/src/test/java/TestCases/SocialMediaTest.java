package TestCases;

import Pages.HomePage;
import Utilitiess.TestListener;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import java.util.ArrayList;

@Listeners(TestListener.class)
public class SocialMediaTest extends BaseTests{
    HomePage home;
    Actions actions;


    @Test
    public void SocialMedia(){
        home = new HomePage(driver);
        actions = new Actions(driver);

//        try {home.closeadds();}
//        catch (Exception e){
//            System.out.println("There is no adds");
//        }
        home.acceptCookies();

        actions.moveToElement(home.getToSocialMedia());

        home.clickFacebookIcon();
        ArrayList<String> tabs1 = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs1.get(1));
        Assert.assertEquals(driver.getCurrentUrl(),"https://www.facebook.com/almatarapp");
        driver.switchTo().window(tabs1.get(0));

        home.clickTwitterIcon();
        ArrayList<String> tabs2 = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs2.get(2));
        Assert.assertEquals(driver.getCurrentUrl(),"https://x.com/almatarapp");
        driver.switchTo().window(tabs2.get(0));

        home.clickInstagramIcon();
        ArrayList<String> tabs3 = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs3.get(3));
        Assert.assertEquals(driver.getCurrentUrl(),"https://www.instagram.com/almatarapp/");
        driver.switchTo().window(tabs3.get(0));


    }
}
