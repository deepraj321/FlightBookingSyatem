package com.flightbooking.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.flightbooking.constants.FrameworkConstants;

import java.io.IOException;
import java.nio.file.Files;

public final class ExtentReportManager {

    private static ExtentReports extentReports;
    private static final ThreadLocal<ExtentTest> EXTENT_TEST = new ThreadLocal<>();

    private ExtentReportManager() {
    }

    public static void initializeReport() {
        try {
            Files.createDirectories(FrameworkConstants.EXTENT_REPORT_PATH.getParent());
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to create report directory", exception);
        }

        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(FrameworkConstants.EXTENT_REPORT_PATH.toString());
        sparkReporter.config().setDocumentTitle("Flight Booking Automation Report");
        sparkReporter.config().setReportName("Flight Booking Regression Suite");

        extentReports = new ExtentReports();
        extentReports.attachReporter(sparkReporter);
        extentReports.setSystemInfo("Framework", "Selenium Java TestNG");
        extentReports.setSystemInfo("Application", "SkyReserve Flight Booking Demo");
        extentReports.setSystemInfo("Browser", ConfigReader.get("browser"));
        extentReports.setSystemInfo("Headless", ConfigReader.get("headless"));
    }

    public static void createTest(String testName) {
        EXTENT_TEST.set(extentReports.createTest(testName));
    }

    public static ExtentTest getTest() {
        ExtentTest test = EXTENT_TEST.get();
        if (test == null) {
            throw new IllegalStateException("Extent test is not initialized for current thread.");
        }
        return test;
    }

    public static void removeTest() {
        EXTENT_TEST.remove();
    }

    public static void flushReport() {
        if (extentReports != null) {
            extentReports.flush();
        }
    }
}
