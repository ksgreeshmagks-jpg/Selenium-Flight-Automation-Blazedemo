package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

/*
 * Represents Confirmation Page
 * Handles validation of booking success
 */
public class ConfirmationPage {

    WebDriver driver;

    private By confirmationMessage =
            By.xpath("//h1[contains(text(),'Thank you')]");

    public ConfirmationPage(WebDriver driver) {
        this.driver = driver;
    }

    // Wait until confirmation message is visible
    public boolean isBookingSuccessful() {

        WebDriverWait wait = new WebDriverWait(driver,
                Duration.ofSeconds(10));

        wait.until(ExpectedConditions
                .visibilityOfElementLocated(confirmationMessage));

        return driver.findElement(confirmationMessage).isDisplayed();
    }
}