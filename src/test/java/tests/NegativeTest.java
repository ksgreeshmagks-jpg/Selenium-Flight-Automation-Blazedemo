package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

/*
 * Contains Negative Test Cases
 */
public class NegativeTest extends BaseTest {

	// TC05 - Blank credit card
	@Test(groups = "negative")
	public void blankCreditCard() {

		HomePage home = new HomePage(driver);
		ReservePage reserve = new ReservePage(driver);
		PurchasePage purchase = new PurchasePage(driver);

		home.selectCities("Boston", "New York");
		home.clickFindFlights();
		reserve.chooseFlight();

		purchase.enterPassengerDetails("John", "Addr", "NY", "");

		purchase.clickPurchase();

		Assert.assertFalse(driver.getPageSource().contains("Thank you"));
	}

	// TC06 - Invalid characters in credit card
	@Test(groups = "negative")
	public void invalidCreditCard() {

		HomePage home = new HomePage(driver);
		ReservePage reserve = new ReservePage(driver);
		PurchasePage purchase = new PurchasePage(driver);

		home.selectCities("Boston", "New York");
		home.clickFindFlights();
		reserve.chooseFlight();

		purchase.enterPassengerDetails("John", "Addr", "NY", "abcd123");

		purchase.clickPurchase();

		Assert.assertFalse(driver.getPageSource().contains("Thank you"));
	}

	// TC07 - Same departure and destination city

	@Test(groups = "negative")

	public void sameDepartureAndDestination() {

		HomePage home = new HomePage(driver);

		home.selectCities("Boston", "Boston");

		home.clickFindFlights();

		// Verify navigation happens

		Assert.assertTrue(driver.getCurrentUrl()

				.contains("reserve"));

	}
}