package com.flightbooking.base;

import com.flightbooking.driver.DriverFactory;
import com.flightbooking.utils.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public abstract class BaseTest {

    protected WebDriver driver;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {

        DriverFactory.initializeDriver();

        driver = DriverFactory.getDriver();

        driver.get(ConfigReader.get("C:\\Users\\Deepraj\\Downloads\\flight-booking-selenium-java\\flight-booking-selenium-java\\src\\test\\resources\\app"));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        DriverFactory.quitDriver();
    }
}