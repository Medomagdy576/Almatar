package TestCases;

import Pages.HomePage;
import Pages.HotelsPage;
import Utilitiess.TestListener;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import java.util.ArrayList;

@Listeners(TestListener.class)
public class HotelAmenityTest extends BaseTests{
    HomePage home;
    HotelsPage hotel;

    @Test
    public void HotelAmenity(){
        home = new HomePage(driver);
        hotel = new HotelsPage(driver);

        try {home.closeadds();}
        catch (Exception e){
            System.out.println("There is no adds");
        }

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
        Assert.assertEquals(home.checkinDateText(),"15 Dec, 2025");
        Assert.assertEquals(home.checkoutDateText(),"19 Dec, 2025");
        home.clickApplyBtn();
        home.clickStaysSearchBtn();

        hotel.closeAI();

        hotel.airconditionAmenity();
        hotel.openFirstHotelDetails();
        ArrayList<String> tabs1 = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs1.get(1));
        Assert.assertEquals(hotel.getAirConditionWord(),"Air conditioning");


    }

}
