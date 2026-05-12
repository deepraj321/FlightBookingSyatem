package com.flightbooking.tests;

import com.flightbooking.base.BaseTest;
import com.flightbooking.pages.FlightSearchPage;
import com.flightbooking.pages.FlightResultsPage;
import com.flightbooking.pages.PassengerDetailsPage;
import com.flightbooking.utils.DateUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FlightSearchValidationTest extends BaseTest {

    @Test(description = "Verify validation message when origin and destination are the same")
    public void shouldShowValidationWhenOriginAndDestinationAreSame() {
        FlightSearchPage searchPage = new FlightSearchPage(driver)
                .selectRoundTrip()
                .selectFromCity("London")
                .selectToCity("London")
                .selectDepartureDate(DateUtils.futureDate(7))
                .selectReturnDate(DateUtils.futureDate(14))
                .selectPassengerCount("1")
                .selectCabinClass("Economy")
                .searchFlightsExpectingValidationError();

        Assert.assertEquals(
                searchPage.getSearchErrorMessage(),
                "Origin and destination cannot be the same.",
                "Correct validation message should be displayed."
        );
    }

    @Test(description = "Verify return date is mandatory for round-trip flight search")
    public void shouldRequireReturnDateForRoundTrip() {
        FlightSearchPage searchPage = new FlightSearchPage(driver)
                .selectRoundTrip()
                .selectFromCity("Toronto")
                .selectToCity("Dubai")
                .selectDepartureDate(DateUtils.futureDate(12))
                .selectPassengerCount("3")
                .selectCabinClass("Premium Economy")
                .searchFlightsExpectingValidationError();

        Assert.assertEquals(
                searchPage.getSearchErrorMessage(),
                "Please select a return date for round trip.",
                "Correct validation message should be displayed."
        );
    }

    @Test(description = "Verify passenger details validation when mandatory fields are missing")
    public void shouldValidateMandatoryPassengerDetails() {
        FlightResultsPage resultsPage = new FlightSearchPage(driver)
                .selectOneWayTrip()
                .selectFromCity("Singapore")
                .selectToCity("London")
                .selectDepartureDate(DateUtils.futureDate(9))
                .selectPassengerCount("1")
                .selectCabinClass("Economy")
                .searchFlights();

        PassengerDetailsPage passengerDetailsPage = resultsPage
                .selectFirstAvailableFlight()
                .confirmBookingExpectingValidationError();

        Assert.assertEquals(
                passengerDetailsPage.getPassengerErrorMessage(),
                "Please complete all mandatory passenger details.",
                "Correct passenger form validation message should be displayed."
        );
    }
}
