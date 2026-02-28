package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;


  //This class represents the "Reserve" page of BlazeDemo.

public class ReservePage {

    // WebDriver instance to interact with browser
    WebDriver driver;

    /*
     * Locator for the first "Choose This Flight" button.
     * We select the first available flight using index [1].
     */
    private By chooseFlightButton =
            By.xpath("(//input[@value='Choose This Flight'])[1]");

    //Constructor
    public ReservePage(WebDriver driver) {
        this.driver = driver;
    }

    public void chooseFlight() {

        // Create explicit wait object with 10 seconds timeout
        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));

        // Wait until button becomes clickable
        wait.until(ExpectedConditions
                .elementToBeClickable(chooseFlightButton));

        // Click the flight selection button
        driver.findElement(chooseFlightButton).click();
    }
}