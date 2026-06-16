package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;
import java.util.Random;

public class BasePages {
    protected WebDriver driver;
    protected WebDriverWait exwait;
    public BasePages(WebDriver driver){
        this.driver = driver;
        exwait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    JavascriptExecutor js = (JavascriptExecutor) driver;

    // methods

    public void myClick(By locator){
        WebElement element = driver.findElement(locator);
        exwait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }
    public void write(By locator, String value){
        WebElement element = driver.findElement(locator);
        element.clear();
        element.sendKeys(value);
    }
    public void select(By locator, int value){
        List<WebElement> options = driver.findElements(locator);

        for (WebElement option : options){
            Select select_months = new Select(option);
            select_months.selectByIndex(value);
            option.click();
        }
    }
    public void randomBtn(By locator){
        List<WebElement> elements = driver.findElements(locator);
        Random random = new Random();
        int randNumber = random.nextInt(elements.size());

        elements.get(randNumber);
    }
    public String get_text(By locator){
        String element =  driver.findElement(locator).getText();
        return element;
    }
    public void exist(By locator){
        WebElement element = driver.findElement(locator);
        Assert.assertTrue(element.isDisplayed());
    }
    public void add(By locator, int index) throws InterruptedException {
        index = 0;
        WebElement element = driver.findElement(locator);
        for (int i = 0; i < index; i++) {
            if (i != index){
                myClick(locator);
                Thread.sleep(1000);
            }
            else break;
        }
    }

    public void checkCurrency(By locator,String currency, String message){
        WebElement element = driver.findElement(locator);
        String p1 = element.getText();
        Assert.assertTrue(p1.contains(currency),message);
    }

    public double getPrice(By loctaor){
        WebElement element = driver.findElement(loctaor);
        String priceText = element.getText();
        String clean = priceText.replaceAll("[^0-9.]", "");
        return Double.parseDouble(clean);

    }

//    public void checkCurency(By locator){
//        List<WebElement> elements = driver.findElements(locator);
//
//        for (WebElement element : elements){
//            try {
//                Assert.assertTrue(elements.contains("EGP"));
//            }catch (Exception e){
//                System.out.println("The price is visible with another Currency");
//            }
//        }
//    }



    public void printHotelsWithPrices(By locator, By name, By price) {

        List<WebElement> elements = driver.findElements(locator);

        System.out.println("Number of hotels found: " + elements.size());


        for (WebElement element : elements) {
            String hotelName = "";
            String hotelPrice = "";
            try {
                hotelName = element.findElement(name).getText();
            } catch (Exception e) {
                hotelName = "Name not found";
            }
            try {
                hotelPrice = element.findElement(price).getText();
            } catch (Exception e) {
                hotelPrice = "Price not found";
            }

            System.out.println("Hotel: " + hotelName + " | Price: " + hotelPrice);
        }
    }


    public void closeAIIfVisible(By locator) {
        try {

            WebElement element = driver.findElement(locator);

            Thread.sleep(3000);

            if (element.isDisplayed()) {
                element.click();
                System.out.println("AI popup closed.");
            }
        } catch (Exception e) {
            System.out.println("AI popup not found. Continuing...");
        }
    }

    public void jsclick(By locator){
        List<WebElement> popups = driver.findElements(By.cssSelector(".ins-close-button"));
        if (!popups.isEmpty()) {
            popups.get(0).click();
        }
        WebElement element = driver.findElement(locator);
        js.executeScript("arguments[0].scrollIntoView(true);", element);
        js.executeScript("arguments[0].click();", element);

    }

    public void dragSlider(By locator, int xOffset) {
        for (int i = 0; i < 3; i++) {
            try {
                WebElement slider = driver.findElement(locator);

                new Actions(driver)
                        .clickAndHold(slider)
                        .moveByOffset(xOffset, 0)
                        .release()
                        .perform();
                break;
            } catch (StaleElementReferenceException e) {
                System.out.println("Retrying drag due to stale element");
            }
        }
    }
}
