package com.flightbooking.pages;

import com.flightbooking.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public abstract class BasePage {

    protected final WebDriver driver;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
    }

    protected void click(By locator) {
        WebElement element = WaitUtils.waitForClickability(driver, locator);
        scrollIntoView(element);
        element.click();
    }

    protected void type(By locator, String text) {
        WebElement element = WaitUtils.waitForVisibility(driver, locator);
        scrollIntoView(element);
        element.clear();
        element.sendKeys(text);
    }

    protected void selectByVisibleText(By locator, String visibleText) {
        WebElement element = WaitUtils.waitForVisibility(driver, locator);
        scrollIntoView(element);
        new Select(element).selectByVisibleText(visibleText);
    }

    protected void selectByValue(By locator, String value) {
        WebElement element = WaitUtils.waitForVisibility(driver, locator);
        scrollIntoView(element);
        new Select(element).selectByValue(value);
    }

    protected String getText(By locator) {
        return WaitUtils.waitForVisibility(driver, locator).getText().trim();
    }

    protected boolean isDisplayed(By locator) {
        return !driver.findElements(locator).isEmpty() && driver.findElement(locator).isDisplayed();
    }

    protected void scrollIntoView(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
    }
}
