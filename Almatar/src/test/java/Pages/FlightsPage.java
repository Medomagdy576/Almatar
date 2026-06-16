package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FlightsPage extends BasePages{
    public FlightsPage(WebDriver driver) {
        super(driver);
    }

    //Test-Case 5
    private final By flydealAirlineLocator = By.xpath("(//p[normalize-space()='Flyadeal'])[1]");
    private final By verifyFlyadealAirlinesLocator = By.xpath("(//h2[normalize-space()='Flyadeal Airlines Frequent Flights'])[1]");


    public void flydealAirline(){
        myClick(flydealAirlineLocator);
    }
    public void existFlydealAirline(){
        exist(verifyFlyadealAirlinesLocator);
    }

    //Test-Case 9
    private final By jeddahToCairoLocator = By.xpath("(//h3[contains(text(),'Jeddah')])[1]");

    public void existJeddahToCairo(){
        exist(jeddahToCairoLocator);
    }

}
