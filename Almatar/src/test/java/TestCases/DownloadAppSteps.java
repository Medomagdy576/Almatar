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
public class DownloadAppSteps extends BaseTests{
    HomePage home;
    Actions actions;


    @Test
    public void DownloadApps(){
        home = new HomePage(driver);
        actions = new Actions(driver);

        try {home.closeadds();}
        catch (Exception e){
            System.out.println("There is no adds");
        }
        home.acceptCookies();

        actions.moveToElement(home.gotoDownloadApp());

        home.downloadFromGooglePlay();
        ArrayList<String> tabs1 = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs1.get(1));
        Assert.assertEquals(driver.getCurrentUrl(),"https://play.google.com/store/apps/details?id=com.almatar");
        driver.switchTo().window(tabs1.get(0));

        home.downloadFromAppStore();
        ArrayList<String> tabs2 = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs2.get(2));
        Assert.assertEquals(driver.getCurrentUrl(),"https://apps.apple.com/us/app/almatar-book-travel-save/id1440595039");
        driver.switchTo().window(tabs2.get(0));

        home.downloadFromAppGallery();
        ArrayList<String> tabs3 = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs3.get(3));
        Assert.assertEquals(driver.getCurrentUrl(),"https://appgallery.huawei.com/#/app/C102575519");
        driver.switchTo().window(tabs3.get(0));

    }
}
