package com.flightbooking.utils;

import com.flightbooking.constants.FrameworkConstants;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public final class ConfigReader {

    private static final Properties PROPERTIES = new Properties();

    static {
        try (FileInputStream fileInputStream = new FileInputStream(FrameworkConstants.CONFIG_PATH.toFile())) {
            PROPERTIES.load(fileInputStream);
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to load config file: " + FrameworkConstants.CONFIG_PATH, exception);
        }
    }

    private ConfigReader() {
    }

    public static String get(String key) {
        String systemValue = System.getProperty(key);
        if (systemValue != null && !systemValue.trim().isEmpty()) {
            return systemValue.trim();
        }
        String propertyValue = PROPERTIES.getProperty(key);
        if (propertyValue == null) {
            throw new IllegalArgumentException("Missing configuration key: " + key);
        }
        return propertyValue.trim();
    }

    public static int getInt(String key) {
        return Integer.parseInt(get(key));
    }

    public static boolean getBoolean(String key) {
        return Boolean.parseBoolean(get(key));
    }
}
