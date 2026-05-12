package com.flightbooking.pages;

import com.flightbooking.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PassengerDetailsPage extends BasePage {

    private final By passengerSection = By.id("passenger-section");
    private final By selectedFlightSummary = By.id("selected-flight-summary");
    private final By titleDropdown = By.id("title");
    private final By firstNameInput = By.id("first-name");
    private final By lastNameInput = By.id("last-name");
    private final By emailInput = By.id("email");
    private final By phoneInput = By.id("phone");
    private final By passportInput = By.id("passport-number");
    private final By seatPreferenceDropdown = By.id("seat-preference");
    private final By mealPreferenceDropdown = By.id("meal-preference");
    private final By termsCheckbox = By.id("terms");
    private final By confirmBookingButton = By.id("confirm-booking");
    private final By passengerError = By.id("passenger-error");

    public PassengerDetailsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isPassengerSectionDisplayed() {
        WaitUtils.waitForVisibility(driver, passengerSection);
        return isDisplayed(passengerSection);
    }

    public String getSelectedFlightSummary() {
        return getText(selectedFlightSummary);
    }

    public PassengerDetailsPage selectTitle(String title) {
        selectByVisibleText(titleDropdown, title);
        return this;
    }

    public PassengerDetailsPage enterFirstName(String firstName) {
        type(firstNameInput, firstName);
        return this;
    }

    public PassengerDetailsPage enterLastName(String lastName) {
        type(lastNameInput, lastName);
        return this;
    }

    public PassengerDetailsPage enterEmail(String email) {
        type(emailInput, email);
        return this;
    }

    public PassengerDetailsPage enterPhone(String phone) {
        type(phoneInput, phone);
        return this;
    }

    public PassengerDetailsPage enterPassportNumber(String passportNumber) {
        type(passportInput, passportNumber);
        return this;
    }

    public PassengerDetailsPage selectSeatPreference(String seatPreference) {
        selectByVisibleText(seatPreferenceDropdown, seatPreference);
        return this;
    }

    public PassengerDetailsPage selectMealPreference(String mealPreference) {
        selectByVisibleText(mealPreferenceDropdown, mealPreference);
        return this;
    }

    public PassengerDetailsPage acceptTermsAndConditions() {
        click(termsCheckbox);
        return this;
    }

    public BookingConfirmationPage confirmBooking() {
        click(confirmBookingButton);
        return new BookingConfirmationPage(driver);
    }

    public PassengerDetailsPage confirmBookingExpectingValidationError() {
        click(confirmBookingButton);
        return this;
    }

    public String getPassengerErrorMessage() {
        return getText(passengerError);
    }
}
