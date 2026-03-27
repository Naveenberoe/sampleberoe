package com.hybrid.framework.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class ConfigReader {

    private static final Properties DEFAULT_PROPERTIES = new Properties();
    private static final Properties ENV_PROPERTIES = new Properties();

    static {
        try (InputStream input = ConfigReader.class.getClassLoader()
                .getResourceAsStream("config/config.properties")) {
            if (input == null) {
                throw new IllegalStateException("Could not find config/config.properties in classpath");
            }
            DEFAULT_PROPERTIES.load(input);

            String runtimeEnv = System.getProperty("env");
            if (runtimeEnv == null || runtimeEnv.isBlank()) {
                runtimeEnv = DEFAULT_PROPERTIES.getProperty("env", "qa");
            }

            String envFile = "config/" + runtimeEnv.trim().toLowerCase() + ".properties";
            try (InputStream envInput = ConfigReader.class.getClassLoader().getResourceAsStream(envFile)) {
                if (envInput != null) {
                    ENV_PROPERTIES.load(envInput);
                }
            }
        } catch (IOException e) {
            throw new IllegalStateException("Failed to load framework configuration", e);
        }
    }

    private ConfigReader() {
    }

    public static String get(String key) {
        String systemValue = System.getProperty(key);
        if (systemValue != null && !systemValue.isBlank()) {
            return systemValue;
        }

        String envValue = ENV_PROPERTIES.getProperty(key);
        if (envValue != null && !envValue.isBlank()) {
            return envValue;
        }

        return DEFAULT_PROPERTIES.getProperty(key);
    }

    public static boolean getBoolean(String key) {
        return Boolean.parseBoolean(get(key));
    }

    public static int getInt(String key) {
        return Integer.parseInt(get(key));
    }

    public static int getIntOrDefault(String key, int defaultValue) {
        String value = get(key);
        if (value == null || value.isBlank()) {
            return defaultValue;
        }
        return Integer.parseInt(value);
    }
}
