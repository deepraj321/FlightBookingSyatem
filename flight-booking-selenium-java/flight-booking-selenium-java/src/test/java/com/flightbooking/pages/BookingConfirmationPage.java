package com.flightbooking.pages;

import com.flightbooking.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BookingConfirmationPage extends BasePage {

    private final By confirmationSection = By.id("confirmation-section");
    private final By confirmationMessage = By.id("confirmation-message");
    private final By bookingReference = By.id("booking-reference");
    private final By confirmedPassenger = By.id("confirmed-passenger");
    private final By confirmedRoute = By.id("confirmed-route");
    private final By confirmedTripType = By.id("confirmed-trip-type");
    private final By confirmedDates = By.id("confirmed-dates");
    private final By confirmedFlight = By.id("confirmed-flight");
    private final By confirmedCabin = By.id("confirmed-cabin");
    private final By confirmedSeat = By.id("confirmed-seat");
    private final By confirmedMeal = By.id("confirmed-meal");

    public BookingConfirmationPage(WebDriver driver) {
        super(driver);
    }

    public boolean isConfirmationDisplayed() {
        WaitUtils.waitForVisibility(driver, confirmationSection);
        return isDisplayed(confirmationSection);
    }

    public String getConfirmationMessage() {
        return getText(confirmationMessage);
    }

    public String getBookingReference() {
        return getText(bookingReference);
    }

    public String getConfirmedPassenger() {
        return getText(confirmedPassenger);
    }

    public String getConfirmedRoute() {
        return getText(confirmedRoute);
    }

    public String getConfirmedTripType() {
        return getText(confirmedTripType);
    }

    public String getConfirmedDates() {
        return getText(confirmedDates);
    }

    public String getConfirmedFlight() {
        return getText(confirmedFlight);
    }

    public String getConfirmedCabin() {
        return getText(confirmedCabin);
    }

    public String getConfirmedSeat() {
        return getText(confirmedSeat);
    }

    public String getConfirmedMeal() {
        return getText(confirmedMeal);
    }
}
