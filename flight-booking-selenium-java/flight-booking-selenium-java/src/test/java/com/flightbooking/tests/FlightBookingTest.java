package com.flightbooking.tests;

import com.flightbooking.base.BaseTest;
import com.flightbooking.pages.BookingConfirmationPage;
import com.flightbooking.pages.FlightResultsPage;
import com.flightbooking.pages.FlightSearchPage;
import com.flightbooking.pages.PassengerDetailsPage;
import com.flightbooking.utils.DateUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FlightBookingTest extends BaseTest {

    @Test(description = "Verify that a user can book a round-trip flight successfully")
    public void shouldBookRoundTripFlightSuccessfully() {
        String departureDate = DateUtils.futureDate(15);
        String returnDate = DateUtils.futureDate(25);

        FlightSearchPage searchPage = new FlightSearchPage(driver);

        FlightResultsPage resultsPage = searchPage
                .selectRoundTrip()
                .selectFromCity("New York")
                .selectToCity("London")
                .selectDepartureDate(departureDate)
                .selectReturnDate(returnDate)
                .selectPassengerCount("2")
                .selectCabinClass("Business")
                .selectPreferredAirline("SkyJet")
                .searchFlights();

        Assert.assertTrue(resultsPage.isResultsSectionDisplayed(), "Flight results section should be visible.");
        Assert.assertTrue(resultsPage.getSearchSummary().contains("Round Trip"), "Search summary should contain trip type.");
        Assert.assertTrue(resultsPage.getSearchSummary().contains("New York to London"), "Search summary should contain route.");
        Assert.assertEquals(resultsPage.getAvailableFlightCount(), 1, "Preferred airline filter should show one flight.");

        PassengerDetailsPage passengerDetailsPage = resultsPage.selectFlightByAirline("SkyJet");

        Assert.assertTrue(passengerDetailsPage.isPassengerSectionDisplayed(), "Passenger section should be visible.");
        Assert.assertTrue(passengerDetailsPage.getSelectedFlightSummary().contains("SkyJet"), "Selected flight should be SkyJet.");

        BookingConfirmationPage confirmationPage = passengerDetailsPage
                .selectTitle("Mr")
                .enterFirstName("Saif")
                .enterLastName("Ahmed")
                .enterEmail("saif.ahmed@example.com")
                .enterPhone("+358401234567")
                .enterPassportNumber("A12345678")
                .selectSeatPreference("Window")
                .selectMealPreference("Halal")
                .acceptTermsAndConditions()
                .confirmBooking();

        Assert.assertTrue(confirmationPage.isConfirmationDisplayed(), "Confirmation section should be displayed.");
        Assert.assertEquals(confirmationPage.getConfirmationMessage(), "Your flight booking has been confirmed.");
        Assert.assertTrue(confirmationPage.getBookingReference().startsWith("SKY-"), "Booking reference should start with SKY-.");
        Assert.assertEquals(confirmationPage.getConfirmedPassenger(), "Mr Saif Ahmed");
        Assert.assertEquals(confirmationPage.getConfirmedRoute(), "New York to London");
        Assert.assertEquals(confirmationPage.getConfirmedTripType(), "Round Trip");
        Assert.assertEquals(confirmationPage.getConfirmedDates(), departureDate + " to " + returnDate);
        Assert.assertEquals(confirmationPage.getConfirmedFlight(), "SkyJet SR-204");
        Assert.assertEquals(confirmationPage.getConfirmedCabin(), "Business");
        Assert.assertEquals(confirmationPage.getConfirmedSeat(), "Window");
        Assert.assertEquals(confirmationPage.getConfirmedMeal(), "Halal");
    }

    @Test(description = "Verify that a user can book a one-way flight successfully")
    public void shouldBookOneWayFlightSuccessfully() {
        String departureDate = DateUtils.futureDate(10);

        FlightSearchPage searchPage = new FlightSearchPage(driver)
                .selectOneWayTrip()
                .selectFromCity("Dubai")
                .selectToCity("Singapore")
                .selectDepartureDate(departureDate)
                .selectPassengerCount("1")
                .selectCabinClass("Economy")
                .selectPreferredAirline("Any Airline");

        Assert.assertFalse(searchPage.isReturnDateVisible(), "Return date should be hidden for one-way trip.");

        FlightResultsPage resultsPage = searchPage.searchFlights();
        Assert.assertTrue(resultsPage.isResultsSectionDisplayed(), "Flight results section should be visible.");
        Assert.assertTrue(resultsPage.getAvailableFlightCount() >= 1, "At least one flight should be available.");

        PassengerDetailsPage passengerDetailsPage = resultsPage.selectFirstAvailableFlight();

        BookingConfirmationPage confirmationPage = passengerDetailsPage
                .selectTitle("Ms")
                .enterFirstName("Aisha")
                .enterLastName("Khan")
                .enterEmail("aisha.khan@example.com")
                .enterPhone("+971501234567")
                .enterPassportNumber("B98765432")
                .selectSeatPreference("Aisle")
                .selectMealPreference("Vegetarian")
                .acceptTermsAndConditions()
                .confirmBooking();

        Assert.assertTrue(confirmationPage.isConfirmationDisplayed(), "Confirmation section should be displayed.");
        Assert.assertEquals(confirmationPage.getConfirmedPassenger(), "Ms Aisha Khan");
        Assert.assertEquals(confirmationPage.getConfirmedRoute(), "Dubai to Singapore");
        Assert.assertEquals(confirmationPage.getConfirmedTripType(), "One Way");
        Assert.assertEquals(confirmationPage.getConfirmedDates(), departureDate);
        Assert.assertEquals(confirmationPage.getConfirmedCabin(), "Economy");
        Assert.assertEquals(confirmationPage.getConfirmedSeat(), "Aisle");
        Assert.assertEquals(confirmationPage.getConfirmedMeal(), "Vegetarian");
    }
}
