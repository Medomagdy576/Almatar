package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HotelsPage extends BasePages{
    public HotelsPage(WebDriver driver) {
        super(driver);
    }

    private final By closeAILocator = By.cssSelector("[class=\"rivi-info__action\"]");


    private final By rating5StarLocator = By.xpath("(//div[@class='p-checkbox-box'])[2]");

    private final By hotelsListLocator = By.cssSelector("[class=\"hotel-item__info hotelsContent\"]");
    private final By hotelNameLocator = By.cssSelector("[class=\"p-element hotel-item__name\"]");
    private final By hotelPriceLocator = By.cssSelector("[class=\"hotel-item__prices--current ng-star-inserted\"]");



    public void closeAI(){
        closeAIIfVisible(closeAILocator);
    }

    public void rating5Star(){
        myClick(rating5StarLocator);
    }
    public void printHotelsNameAndPrice(){
        printHotelsWithPrices(hotelsListLocator,hotelNameLocator,hotelPriceLocator);
    }


    //Test-Case 6
    private final By verifyHotelsfoundinDubaiLocator = By.xpath("(//h3[contains(text(),'16546 Hotels found in Dubai,')])[1]");

    public void existHotelsFoundInDubai(){
        exist(verifyHotelsfoundinDubaiLocator);
    }


    //Test-Case 7
    private final By srcPriceRangeLocator = By.xpath("(//span[@class='p-slider-handle p-slider-handle-active ng-star-inserted'])[1]");
    private final By distPriceRangeLocator = By.xpath("(//span[@class='p-slider-handle ng-star-inserted'])[1]");

    public WebElement srcToMaxPriceRange(){
       return driver.findElement(srcPriceRangeLocator);
    }
    public WebElement distToMaxPriceRange(){
        return driver.findElement(distPriceRangeLocator);
    }

    public void minSlider(int offset){
        dragSlider(srcPriceRangeLocator, offset);
    }
    public void maxSlider(int offset){
        dragSlider(distPriceRangeLocator, offset);
    }

    //Test-Case 11
    private final By airconditionAmenityLocator = By.xpath("(//span[normalize-space()='Air conditioning'])[1]");
    private final By imgOfHotelWithAirCondditionLocator = By.xpath("(//img[@id='thump-sant-feliu-de-llobregat-hotel-sb-win-4839165'])[1]");
    private final By verifyThereAirConditionLocator = By.xpath("(//p[@class='hotel-room__card-amenity-text'][normalize-space()='Air conditioning'])[1]");


    public void airconditionAmenity(){
        myClick(airconditionAmenityLocator);
    }
    public void openFirstHotelDetails(){
        myClick(imgOfHotelWithAirCondditionLocator);
    }
    public String getAirConditionWord(){
        return get_text(verifyThereAirConditionLocator);
    }





}
