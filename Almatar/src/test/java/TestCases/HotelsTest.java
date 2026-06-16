package TestCases;

import Pages.HomePage;
import Pages.HotelsPage;
import Utilitiess.TestListener;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import java.util.ArrayList;

@Listeners(TestListener.class)
public class HotelsTest extends BaseTests{
    HomePage home;
    Actions actions;
    HotelsPage hotel;

    @Test
    public void Hotels(){
        home = new HomePage(driver);
        actions = new Actions(driver);
        hotel = new HotelsPage(driver);

//        try {home.closeadds();}
//        catch (Exception e){
//            System.out.println("There is no adds");
//        }
        home.acceptCookies();

        actions.moveToElement(home.dubai_TopHotelsElement());
        home.dubai_TopHotels();
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(1));
        hotel.closeAI();
        hotel.existHotelsFoundInDubai();


    }


}
