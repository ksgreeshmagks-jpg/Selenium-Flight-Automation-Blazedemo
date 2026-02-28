package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

/*
 Represents Purchase Page
 Handles passenger and payment details
 */
public class PurchasePage {

	WebDriver driver;

	// Locators
	private By nameField = By.id("inputName");
	private By addressField = By.id("address");
	private By cityField = By.id("city");
	private By creditCardField = By.id("creditCardNumber");
	private By purchaseButton = By.xpath("//input[@value='Purchase Flight']");

	public PurchasePage(WebDriver driver) {
		this.driver = driver;
	}

	// Enter passenger details
	public void enterPassengerDetails(String name, String address, String city, String cardNumber) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

// Wait until Purchase page loads
		wait.until(ExpectedConditions.visibilityOfElementLocated(nameField));

		driver.findElement(nameField).sendKeys(name);
		driver.findElement(addressField).sendKeys(address);
		driver.findElement(cityField).sendKeys(city);
		driver.findElement(creditCardField).sendKeys(cardNumber);
	}

	// Click Purchase button
	public void clickPurchase() {
		driver.findElement(purchaseButton).click();
	}
}