package tests;

import org.testng.Assert;
import org.testng.annotations.*;
import pages.*;

/*
 * Contains Smoke, Functional and Data-driven tests
 */
public class FlightBookingTest extends BaseTest {

    // TC01 - Homepage loads
    @Test(groups = "smoke")
    public void verifyHomePageLoads() {

        HomePage home = new HomePage(driver);
        Assert.assertTrue(driver.getTitle().contains("BlazeDemo"));
    }

    // TC02 - Search flights
    @Test(groups = "functional")
    public void searchFlights() {

        HomePage home = new HomePage(driver);

        home.selectCities("Boston", "New York");
        home.clickFindFlights();

        Assert.assertTrue(driver.getCurrentUrl()
                .contains("reserve"));
    }

    // TC03 - Complete booking
    @Test(groups = "functional")
    public void completeBooking() {

        HomePage home = new HomePage(driver);
        ReservePage reserve = new ReservePage(driver);
        PurchasePage purchase = new PurchasePage(driver);
        ConfirmationPage confirm = new ConfirmationPage(driver);

        home.selectCities("Boston", "New York");
        home.clickFindFlights();

        reserve.chooseFlight();

        purchase.enterPassengerDetails(
                "John", "Street 1",
                "NY", "123456");

        purchase.clickPurchase();

        Assert.assertTrue(confirm.isBookingSuccessful());
    }

    // TC04 - Data Driven Test
    @DataProvider(name = "bookingData")
    public Object[][] bookingData() {

        return new Object[][]{
                {"Alice", "Addr1", "LA", "11111"},
                {"Bob", "Addr2", "TX", "22222"}
        };
    }

    @Test(dataProvider = "bookingData", groups = "functional")
    public void multipleBookings(String name,
                                 String addr,
                                 String city,
                                 String card) {

        HomePage home = new HomePage(driver);
        ReservePage reserve = new ReservePage(driver);
        PurchasePage purchase = new PurchasePage(driver);
        ConfirmationPage confirm = new ConfirmationPage(driver);

        home.selectCities("Boston", "New York");
        home.clickFindFlights();
        reserve.chooseFlight();

        purchase.enterPassengerDetails(name, addr, city, card);
        purchase.clickPurchase();

        Assert.assertTrue(confirm.isBookingSuccessful());
    }
}