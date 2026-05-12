package com.flightbooking.pages;

import com.flightbooking.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FlightResultsPage extends BasePage {

    private final By resultsSection = By.id("results-section");
    private final By searchSummary = By.id("search-summary");
    private final By flightCards = By.cssSelector(".flight-card");
    private final By firstFlightButton = By.cssSelector(".select-flight");

    public FlightResultsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isResultsSectionDisplayed() {
        WaitUtils.waitForVisibility(driver, resultsSection);
        return isDisplayed(resultsSection);
    }

    public String getSearchSummary() {
        return getText(searchSummary);
    }

    public int getAvailableFlightCount() {
        WaitUtils.waitForVisibility(driver, flightCards);
        return driver.findElements(flightCards).size();
    }

    public PassengerDetailsPage selectFirstAvailableFlight() {
        click(firstFlightButton);
        return new PassengerDetailsPage(driver);
    }

    public PassengerDetailsPage selectFlightByAirline(String airline) {
        By selectFlightButton = By.xpath("//div[contains(@class,'flight-card')][.//h3[normalize-space()='" + airline + "']]//button[contains(@class,'select-flight')]");
        click(selectFlightButton);
        return new PassengerDetailsPage(driver);
    }
}
