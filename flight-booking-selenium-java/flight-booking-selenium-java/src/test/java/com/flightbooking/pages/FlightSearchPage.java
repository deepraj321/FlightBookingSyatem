package com.flightbooking.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FlightSearchPage extends BasePage {

    private final By oneWayRadio = By.id("trip-one-way");
    private final By roundTripRadio = By.id("trip-round-trip");
    private final By fromCityDropdown = By.id("from-city");
    private final By toCityDropdown = By.id("to-city");
    private final By departureDateInput = By.id("departure-date");
    private final By returnDateInput = By.id("return-date");
    private final By returnDateGroup = By.id("return-date-group");
    private final By passengerCountDropdown = By.id("passenger-count");
    private final By cabinClassDropdown = By.id("cabin-class");
    private final By preferredAirlineDropdown = By.id("preferred-airline");
    private final By searchFlightsButton = By.id("search-flights");
    private final By searchError = By.id("search-error");

    public FlightSearchPage(WebDriver driver) {
        super(driver);
    }

    public FlightSearchPage selectOneWayTrip() {
        click(oneWayRadio);
        return this;
    }

    public FlightSearchPage selectRoundTrip() {
        click(roundTripRadio);
        return this;
    }

    public FlightSearchPage selectFromCity(String city) {
        selectByVisibleText(fromCityDropdown, city);
        return this;
    }

    public FlightSearchPage selectToCity(String city) {
        selectByVisibleText(toCityDropdown, city);
        return this;
    }

    public FlightSearchPage selectDepartureDate(String departureDate) {
        type(departureDateInput, departureDate);
        return this;
    }

    public FlightSearchPage selectReturnDate(String returnDate) {
        type(returnDateInput, returnDate);
        return this;
    }

    public FlightSearchPage selectPassengerCount(String count) {
        selectByValue(passengerCountDropdown, count);
        return this;
    }

    public FlightSearchPage selectCabinClass(String cabinClass) {
        selectByVisibleText(cabinClassDropdown, cabinClass);
        return this;
    }

    public FlightSearchPage selectPreferredAirline(String airline) {
        selectByVisibleText(preferredAirlineDropdown, airline);
        return this;
    }

    public FlightResultsPage searchFlights() {
        click(searchFlightsButton);
        return new FlightResultsPage(driver);
    }

    public FlightSearchPage searchFlightsExpectingValidationError() {
        click(searchFlightsButton);
        return this;
    }

    public String getSearchErrorMessage() {
        return getText(searchError);
    }

    public boolean isReturnDateVisible() {
        return isDisplayed(returnDateGroup);
    }
}
