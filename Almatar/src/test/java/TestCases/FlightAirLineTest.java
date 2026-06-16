package TestCases;

import Pages.FlightsPage;
import Pages.HomePage;
import Utilitiess.TestListener;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import java.util.ArrayList;

@Listeners(TestListener.class)
public class FlightAirLineTest extends BaseTests{
    HomePage home;
    FlightsPage flight;
    Actions actions;

    @Test
    public void FlightAirLine(){
        home = new HomePage(driver);
        flight = new FlightsPage(driver);
        actions = new Actions(driver);

        try {home.closeadds();}
        catch (Exception e){System.out.println("There is no adds");}
        home.acceptCookies();


        System.out.println(driver.getCurrentUrl());
        actions.moveToElement(home.jeddah_Riyadh_TopFlightsElement());
        home.jeddah_Riyadh_TopFlights();
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(1));
        System.out.println(driver.getCurrentUrl());
        flight.flydealAirline();
        flight.existFlydealAirline();



    }

}
