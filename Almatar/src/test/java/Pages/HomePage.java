package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage extends BasePages{
    public HomePage(WebDriver driver) {
        super(driver);
    }

    private final By closeaddsLocator = By.cssSelector("[d=\"M10.524 12L5 17.524L6.47597 19L12 13.476L17.524 19L19 17.524L13.476 12L19 6.47597L17.524 5L12 10.524L6.47597 5L5 6.47597L10.524 12Z\"]");
    private final By acceptCookiesBtnLocator = By.xpath("(//a[normalize-space()='Accept All'])[1]");


    public void closeadds(){
        myClick(closeaddsLocator);
    }
    public boolean existcloseadds(){
        exist(closeaddsLocator);
        return false;
    }
    public void acceptCookies(){
        myClick(acceptCookiesBtnLocator);
    }


    //Tests-Case 1
    private final By languageSwitcherLocator = By.xpath("(//a)[9]");
    private final By flightarLocator = By.xpath("(//a[@href='/ar/flights/'])[1]");
    private final By hotelsLocator = By.xpath("(//a[@href='/ar/hotels/'])[1]");

    public void clickLanguage(){
        myClick(languageSwitcherLocator);
    }
    public void existFLightarText(){
        exist(flightarLocator);
    }
    public void existHotelsText(){
        exist(hotelsLocator);
    }


    //Test-Case 2
    private final By flightEnLocator = By.xpath("(//a[@href='/en/flights/'])[1]");
    private final By flightSearchFormLocator = By.xpath("(//form[@name='flightsSearch'])[1]");


    public void clickFlight(){
        myClick(flightEnLocator);
    }
    public void flightSearchFormexist(){
        exist(flightSearchFormLocator);
    }

    //Test-Case 3
    private final By destinationInputLocator = By.cssSelector("[id=\"typeahead-http\"]");
    private final By chooseDestinationLocator = By.xpath("(//div[@class='result-item ng-star-inserted'])[1]");
    private final By textDestinationLocator = By.xpath("(//input[@id='typeahead-http'])[1]");
    private final By chekcInandCheckOutDateLocator = By.cssSelector("[class=\"almatar-calendar__value\"]");
    private final By checkinDateLocator = By.cssSelector("[class=\"p-datepicker-group ng-tns-c3821894747-1 ng-star-inserted\"]:nth-child(1) [class=\"ng-tns-c3821894747-1\"]:nth-child(2) [class=\"ng-tns-c3821894747-1 ng-star-inserted\"]:nth-child(2) [class=\"ng-tns-c3821894747-1 ng-star-inserted\"]:nth-child(1)");
    private final By checkoutDateLocator = By.cssSelector("[class=\"p-datepicker-group ng-tns-c3821894747-1 ng-star-inserted\"]:nth-child(1) [class=\"ng-tns-c3821894747-1\"]:nth-child(2) [class=\"ng-tns-c3821894747-1 ng-star-inserted\"]:nth-child(2) [class=\"ng-tns-c3821894747-1 ng-star-inserted\"]:nth-child(5)");
    private final By guestsAndRoomsLocator = By.cssSelector("[class=\"dropdown__item panel-mobile-overlay\"]");
    private final By increaseChildrenBtnLocator = By.xpath("//*[@class=\"increase-2 passenger-control__button decrement ng-star-inserted\"]//*[name()=\"path\"]");
    private final By childAge1Locator = By.xpath("(//span)[21]");
    private final By age2Locator = By.xpath("(//span[@class='children-age__text ng-star-inserted'][contains(text(),'2')])[1]");
    private final By age10Locator = By.xpath("(//span[@class='children-age__text ng-star-inserted'][contains(text(),'10')])[1]");
    private final By childAge2Locator = By.cssSelector("[class=\"children-age__container\"] [class=\"child-content ng-star-inserted\"]:nth-child(2) [class=\"ng-arrow-wrapper\"]");
    private final By applyBtnLocator = By.cssSelector("[class=\"edit-search-sheet__action\"] [type=\"button\"]");
    private final By numberOfAdultsLocator = By.cssSelector("[class=\"passenger-control__counter\"]");
    private final By numberOfChildrensLocator = By.xpath("(//span[contains(text(),'2')])[5]");
    private final By checkinDateTextLocator= By.xpath("(//div[normalize-space()='15 Dec, 2025'])[1]");
    private final By checkoutTextLocator = By.xpath("(//div[normalize-space()='19 Dec, 2025'])[1]");
    private final By staysSearchBtnLocator = By.xpath("(//button[normalize-space()='Stays search'])[1]");


    public String checkinDateText(){
        return get_text(checkinDateTextLocator);
    }
    public String checkoutDateText(){
        return get_text(checkoutTextLocator);
    }
    public String numberOfAdults(){
        return get_text(numberOfAdultsLocator);
    }
    public String numberOfChildrens(){
        return get_text(numberOfChildrensLocator);
    }
    public void fillDestination(String destination){
        write(destinationInputLocator,destination);
    }
    public void chooseDestination(){
        myClick(chooseDestinationLocator);
    }
    public String destinationText(){
        return get_text(textDestinationLocator);
    }
    public void checkInAndOutDate(){
        myClick(chekcInandCheckOutDateLocator);
    }
    public void checkinDate(){
        myClick(checkinDateLocator);
    }
    public void checkoutDate(){
        myClick(checkoutDateLocator);
    }
    public void guestsAndRooms(){
        myClick(guestsAndRoomsLocator);
    }
    public void increaseChildrens(){
        myClick(increaseChildrenBtnLocator);
    }
    public void childAge1(){
        myClick(childAge1Locator);
    }
    public void age2(){
        myClick(age2Locator);
    }
    public void childAge2(){
        myClick(childAge2Locator);
    }
    public WebElement childAge2element(){
        return driver.findElement(childAge2Locator);
    }
    public void age10(){
        myClick(age10Locator);
    }
    public void clickApplyBtn(){
        myClick(applyBtnLocator);
    }
    public void clickStaysSearchBtn(){
        myClick(staysSearchBtnLocator);
    }



    //Test-Case 4
    private final By contactusLinkLocator = By.xpath("(//a[normalize-space()='contact us'])[1]");


    public void clickContactUsLink(){
        myClick(contactusLinkLocator);
    }


    //Test-Case 5
    private final By jeddah_Riyadh_TopFlightsLocator = By.xpath("(//a[normalize-space()='Jeddah - Riyadh'])[1]");


    public WebElement jeddah_Riyadh_TopFlightsElement() {
        return driver.findElement(jeddah_Riyadh_TopFlightsLocator);
    }
    public void jeddah_Riyadh_TopFlights(){
        myClick(jeddah_Riyadh_TopFlightsLocator);
    }

    //Test-Case 6
    private final By dubai_TopHotelsLocator = By.xpath("(//a[normalize-space()='Dubai'])[1]");

    public WebElement dubai_TopHotelsElement(){
        return driver.findElement(dubai_TopHotelsLocator);
    }
    public void dubai_TopHotels(){
        myClick(dubai_TopHotelsLocator);
    }


    //Test-Case 7
    private final By checkInDate2Locator = By.xpath("(//span[@draggable='false'][normalize-space()='15'])[1]");
    private final By checkOutDate2Locator = By.xpath("(//span[@draggable='false'][normalize-space()='19'])[1]");

    public void checkInDate2(){
        myClick(checkInDate2Locator);
    }
    public void checkOutDate2(){
        myClick(checkOutDate2Locator);
    }

    public String textCheckinDate(){
        return get_text(checkInDate2Locator);
    }
    public String textCheckoutDate(){
        return get_text(checkOutDate2Locator);
    }

    //Test-case 8
    private final By changeCurrencyLocator = By.xpath("(//span[@class='ng-arrow-wrapper'])[2]");
    private final By currencyEgyptLocator = By.xpath("(//div[@class='ng-star-inserted'])[5]");
    private final By checkPriceCurrencyLocator = By.xpath("(//p[@class='hotel-item__prices--current ng-star-inserted'])[1]");


    public void changeCurrencyArrow(){
        myClick(changeCurrencyLocator);
    }
    public void egyptCurrency(){
        myClick(currencyEgyptLocator);
    }
    public void checkPriceCurrency(){
        checkCurrency(checkPriceCurrencyLocator,"EGP","The currency is Wrong");
    }

    //Test-Case 9
    private final By oneWayBtnLocator = By.xpath("(//span[normalize-space()='One Way'])[1]");
    private final By departInputLocator = By.xpath("(//input[@id='typeahead-http'])[1]");
    private final By confirmDepartLocator = By.xpath("(//span[@class='almatar-flights-results__city ng-star-inserted'])[1]");
    private final By goingToInputLocator = By.xpath("(//input[@id='typeahead-http'])[2]");
    private final By confirmGoingToLocator = By.xpath("(//span[@class='almatar-flights-results__city ng-star-inserted'])[1]");
    private final By dateBtnLocator = By.xpath("(//div[@class='almatar-calendar__head'])[1]");
    private final By departDateLocator = By.xpath("(//span[@draggable='false'][normalize-space()='20'])[2]");
    private final By flightSearchBtnLocator = By.xpath("(//button[normalize-space()='Search Flights'])[1]");


    public void clickOneWayBtn(){
        myClick(oneWayBtnLocator);
    }
    public void fillDepart(String name){
        write(departInputLocator,name);
    }
    public void confirmDepart(){
        myClick(confirmDepartLocator);
    }
    public void fillGoingTO(String name){
        write(goingToInputLocator,name);
    }
    public void confirmGoingTo(){
        myClick(confirmGoingToLocator);
    }
    public void clickDateBtn(){
        myClick(dateBtnLocator);
    }
    public void selectDepartDate(){
        myClick(departDateLocator);
    }
    public void clickFlightSearchBtn(){
        myClick(flightSearchBtnLocator);
    }


    //test-Case 10
    private final By facebookIconLocator = By.xpath("(//img[@alt='facebook'])[1]");
    private final By twitterIconLocator = By.xpath("(//img[@alt='twitter'])[1]");
    private final By instagramIconLocator = By.xpath("(//img[@alt='instagram'])[1]");

    public WebElement getToSocialMedia(){
        return driver.findElement(facebookIconLocator);
    }
    public void clickFacebookIcon(){
        myClick(facebookIconLocator);
    }
    public void clickTwitterIcon(){
        myClick(twitterIconLocator);
    }
    public void clickInstagramIcon(){
        myClick(instagramIconLocator);
    }

    //Test-Case 12
    private final By googlePlayIconLocator = By.xpath("(//img[@alt='playstore-download'])[1]");
    private final By appStoreIconLocator = By.xpath("(//img[@alt='appstore-download'])[1]");
    private final By appgalleryIconLocator = By.xpath("(//img[@alt='appgallery-download'])[1]");


    public WebElement gotoDownloadApp(){
        return driver.findElement(appgalleryIconLocator);
    }
    public void downloadFromGooglePlay(){
        myClick(googlePlayIconLocator);
    }
    public void downloadFromAppStore(){
        myClick(appStoreIconLocator);
    }
    public void downloadFromAppGallery(){
        myClick(appgalleryIconLocator);
    }

    //Test-Case 13
    private final By aboutUsLinkLocator = By.xpath("(//a[normalize-space()='About Us'])[1]");

    public WebElement gotoAboutUs(){
        return driver.findElement(aboutUsLinkLocator);
    }
    public void clickOnAboutUs(){
        myClick(aboutUsLinkLocator);
    }


}
