package TestCases;

import Pages.FlightsPage;
import Pages.HomePage;
import Pages.HotelsPage;
import Utilitiess.TestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(TestListener.class)
public class OneWayFlightTest extends BaseTests{
    HomePage home;
    FlightsPage flight;

    @Test
    public void OneWayFlight(){
        home = new HomePage(driver);
        flight = new FlightsPage(driver);

//        try {home.closeadds();}
//        catch (Exception e){
//            System.out.println("There is no adds");
//        }
        home.acceptCookies();

        home.clickFlight();
        home.clickOneWayBtn();
        home.fillDepart("Jeddah");
        home.confirmDepart();
        home.fillGoingTO("Cairo");
        home.confirmGoingTo();
        home.clickDateBtn();
        home.selectDepartDate();
        home.clickFlightSearchBtn();
        flight.existJeddahToCairo();

    }

}
