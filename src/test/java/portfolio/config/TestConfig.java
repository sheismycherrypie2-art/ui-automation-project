package portfolio.config;

import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;
import java.util.Properties;

public final class TestConfig {
    private static final Properties DEFAULTS = loadDefaults();

    private TestConfig() { }

    private static Properties loadDefaults() {
        Properties properties = new Properties();
        try (InputStream input = TestConfig.class.getResourceAsStream("/config.properties")) {
            if (input == null) {
                throw new IllegalStateException("config.properties not found");
            }
            properties.load(input);
            return properties;
        } catch (IOException e) {
            throw new IllegalStateException("Cannot read config.properties", e);
        }
    }

    public static String get(String key) {
        String value = System.getProperty(key, DEFAULTS.getProperty(key));
        if (value == null) {
            throw new IllegalArgumentException("Unknown config key: " + key);
        }
        return value.trim();
    }

    public static String required(String key) {
        String value = get(key);
        if (value.isBlank()) {
            throw new IllegalArgumentException("Empty required config key: " + key);
        }
        return value;
    }

    public static Duration seconds(String key) {
        long seconds = Long.parseLong(required(key));
        if (seconds <= 0) {
            throw new IllegalArgumentException(key + " must be positive");
        }
        return Duration.ofSeconds(seconds);
    }

    public static boolean flag(String key) {
        String value = required(key);
        if (!value.equalsIgnoreCase("true") && !value.equalsIgnoreCase("false")) {
            throw new IllegalArgumentException(key + " must be true or false");
        }
        return Boolean.parseBoolean(value);
    }
}
