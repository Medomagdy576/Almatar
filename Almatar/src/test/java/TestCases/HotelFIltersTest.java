package TestCases;

import Pages.HomePage;
import Pages.HotelsPage;
import Utilitiess.TestListener;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(TestListener.class)
public class HotelFIltersTest extends BaseTests{
    HomePage home;
    HotelsPage hotel;


    @Test
    public void HotelRatings() throws InterruptedException {
        home = new HomePage(driver);
        hotel = new HotelsPage(driver);

//        home.closeadds();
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
        home.childAge2();
        home.age10();
        Assert.assertEquals(home.numberOfAdults(),"2");
        Assert.assertEquals(home.numberOfChildrens(),"2");
        Assert.assertEquals(home.checkinDateText(),"09 Dec, 2025");
        Assert.assertEquals(home.checkoutDateText(),"13 Dec, 2025");
        home.clickApplyBtn();
        home.clickStaysSearchBtn();

        hotel.closeAI();

        hotel.rating5Star();
        hotel.printHotelsNameAndPrice();



    }

}
