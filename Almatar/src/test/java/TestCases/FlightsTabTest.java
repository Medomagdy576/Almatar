package TestCases;

import Pages.BasePages;
import Pages.HomePage;
import Utilitiess.TestListener;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(TestListener.class)
public class FlightsTabTest extends BaseTests {
    HomePage home;


    @Test
    public void flightTabs(){
        home = new HomePage(driver);

        home.closeadds();
        home.acceptCookies();

        home.clickFlight();
        home.flightSearchFormexist();


    }
}
