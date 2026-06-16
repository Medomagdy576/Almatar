package TestCases;

import Pages.HomePage;
import Pages.HotelsPage;
import Utilitiess.TestListener;
import org.openqa.selenium.Alert;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(TestListener.class)
public class CurrencyChangeTest extends BaseTests{
    HomePage home;
    Actions actions;
    HotelsPage hotel;


    @Test
    public void CurrencyChange(){
        home = new HomePage(driver);
        actions = new Actions(driver);
        hotel = new HotelsPage(driver);




//        try {home.closeadds();}
//        catch (Exception e){
//            System.out.println("There is no adds");
//        }

        home.acceptCookies();

        actions.sendKeys(Keys.END).perform();

        home.changeCurrencyArrow();
        home.egyptCurrency();

        actions.sendKeys(Keys.HOME).perform();

        home.fillDestination("Barcelona");
        home.chooseDestination();
        home.checkInAndOutDate();
        home.checkInDate2();
        home.checkOutDate2();
        home.guestsAndRooms();
        home.increaseChildrens();
        home.increaseChildrens();
        home.childAge1();
        home.age2();
        actions.moveToElement(home.childAge2element());
        home.childAge2();
        home.age10();
        home.clickApplyBtn();
        home.clickStaysSearchBtn();
        hotel.closeAI();


        home.checkPriceCurrency();

    }

}
