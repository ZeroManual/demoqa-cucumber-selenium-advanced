package com.demoqa.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class ConfigReader {
    private static final Properties PROPERTIES = new Properties();
    private static boolean loaded = false;

    private ConfigReader() {
    }

    public static synchronized void initProperties() {
        if (loaded) {
            return;
        }
        try (InputStream inputStream = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (inputStream == null) {
                throw new IllegalStateException("config.properties was not found under src/test/resources");
            }
            PROPERTIES.load(inputStream);
            loaded = true;
        } catch (IOException exception) {
            throw new RuntimeException("Unable to load config.properties", exception);
        }
    }

    public static String get(String key) {
        initProperties();
        String systemValue = System.getProperty(key);
        if (systemValue != null && !systemValue.isBlank()) {
            return systemValue.trim();
        }
        String value = PROPERTIES.getProperty(key);
        if (value == null) {
            throw new IllegalArgumentException("Missing property: " + key);
        }
        return value.trim();
    }

    public static int getInt(String key) {
        String value = get(key);
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("Invalid integer value for property '" + key + "': " + value, exception);
        }
    }

    public static boolean getBoolean(String key) {
        String value = get(key);
        if (!value.equalsIgnoreCase("true") && !value.equalsIgnoreCase("false")) {
            throw new IllegalArgumentException("Invalid boolean value for property '" + key + "': " + value + ". Allowed values are true or false.");
        }
        return Boolean.parseBoolean(value);
    }
}
