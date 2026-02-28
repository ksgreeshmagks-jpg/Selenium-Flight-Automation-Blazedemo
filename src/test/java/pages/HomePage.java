package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

//This class represents the BlazeDemo Home Page

public class HomePage {

    WebDriver driver;

    // Locators
    private By departureDropdown = By.name("fromPort");
    private By destinationDropdown = By.name("toPort");
    private By findFlightsButton = By.xpath("//input[@value='Find Flights']");

    // Constructor
    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    // Method to select departure and destination cities
    public void selectCities(String fromCity, String toCity) {
        Select from = new Select(driver.findElement(departureDropdown));
        from.selectByVisibleText(fromCity);

        Select to = new Select(driver.findElement(destinationDropdown));
        to.selectByVisibleText(toCity);
    }

    // Click Find Flights
    public void clickFindFlights() {
        driver.findElement(findFlightsButton).click();
    }
}