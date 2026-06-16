package TestCases;

import Pages.HomePage;
import Pages.HotelsPage;
import Utilitiess.TestListener;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(TestListener.class)
public class HotelFilters2Test extends BaseTests{
    HomePage home;
    HotelsPage hotel;
    Actions actions;

    @Test
    public void HotelFilters2() throws InterruptedException {
        home = new HomePage(driver);
        hotel = new HotelsPage(driver);
        actions = new Actions(driver);

//        try {home.closeadds();}
//        catch (Exception e){
//            System.out.println("There is no adds");
//        }
        home.acceptCookies();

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
        Assert.assertEquals(home.numberOfAdults(),"2");
        Assert.assertEquals(home.numberOfChildrens(),"2");
        Assert.assertEquals(home.checkinDateText(),"15 Dec, 2025");
        Assert.assertEquals(home.checkoutDateText(),"19 Dec, 2025");
        home.clickApplyBtn();
        home.clickStaysSearchBtn();

        hotel.closeAI();


        actions.moveToElement(hotel.srcToMaxPriceRange());
        int minX = hotel.srcToMaxPriceRange().getLocation().getX();
        int maxX = hotel.distToMaxPriceRange().getLocation().getX();
        hotel.minSlider(minX);
        hotel.maxSlider(maxX);


        Thread.sleep(5000);
        hotel.printHotelsNameAndPrice();


    }
}
