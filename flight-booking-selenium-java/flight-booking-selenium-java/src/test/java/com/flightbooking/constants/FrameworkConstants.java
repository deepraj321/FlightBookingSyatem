package com.flightbooking.constants;

import java.nio.file.Path;
import java.nio.file.Paths;

public final class FrameworkConstants {

    private FrameworkConstants() {
    }

    public static final String USER_DIR = System.getProperty("user.dir");
    public static final Path CONFIG_PATH = Paths.get(USER_DIR, "src", "test", "resources", "config", "config.properties");
    public static final Path SCREENSHOT_DIR = Paths.get(USER_DIR, "test-output", "screenshots");
    public static final Path EXTENT_REPORT_PATH = Paths.get(USER_DIR, "test-output", "extent-report.html");
}
