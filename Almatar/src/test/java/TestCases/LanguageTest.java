package TestCases;

import Pages.HomePage;
import Utilitiess.TestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(TestListener.class)
public class LanguageTest extends BaseTests{
    HomePage home;

    @Test
    public void Language(){
        home = new HomePage(driver);

        home.closeadds();
        home.acceptCookies();

        home.clickLanguage();
        home.existFLightarText();
        home.existHotelsText();

    }



}
