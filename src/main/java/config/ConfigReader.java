package config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Single place to read framework configuration.
 * <p>
 * Lookup order for every key:
 * <ol>
 *     <li>JVM system property ({@code -Dbrowser=chrome})</li>
 *     <li>Environment variable in UPPER_SNAKE_CASE ({@code BROWSER=chrome}, {@code BASE_URL=...})</li>
 *     <li>{@code src/main/resources/config.properties}</li>
 * </ol>
 */
public final class ConfigReader {

    private static final String CONFIG_FILE = "config.properties";
    private static final Properties PROPERTIES = load();

    private ConfigReader() {
    }

    private static Properties load() {
        Properties properties = new Properties();
        try (InputStream in = ConfigReader.class.getClassLoader().getResourceAsStream(CONFIG_FILE)) {
            if (in == null) {
                throw new IllegalStateException(CONFIG_FILE + " was not found on the classpath");
            }
            properties.load(in);
        } catch (IOException e) {
            throw new IllegalStateException("Could not read " + CONFIG_FILE, e);
        }
        return properties;
    }

    public static String get(String key) {
        String value = System.getProperty(key);
        if (isBlank(value)) {
            value = System.getenv(toEnvName(key));
        }
        if (isBlank(value)) {
            value = PROPERTIES.getProperty(key);
        }
        return value == null ? null : value.trim();
    }

    public static String get(String key, String defaultValue) {
        String value = get(key);
        return isBlank(value) ? defaultValue : value;
    }

    public static int getInt(String key, int defaultValue) {
        String value = get(key);
        return isBlank(value) ? defaultValue : Integer.parseInt(value);
    }

    public static boolean getBoolean(String key, boolean defaultValue) {
        String value = get(key);
        return isBlank(value) ? defaultValue : Boolean.parseBoolean(value);
    }

    // ---- Typed shortcuts for the keys the framework uses ----

    public static String baseUrl() {
        return get("baseUrl");
    }

    /** Builds a full URL from a path relative to {@link #baseUrl()}, e.g. {@code url("index.php?route=account/login")}. */
    public static String url(String relativePath) {
        String base = baseUrl();
        if (base.endsWith("/") && relativePath.startsWith("/")) {
            return base + relativePath.substring(1);
        }
        if (!base.endsWith("/") && !relativePath.startsWith("/")) {
            return base + "/" + relativePath;
        }
        return base + relativePath;
    }

    public static String browser() {
        return get("browser", "edge");
    }

    public static boolean headless() {
        return getBoolean("headless", false);
    }

    public static boolean maximize() {
        return getBoolean("maximize", true);
    }

    public static String gridUrl() {
        return get("gridUrl", "");
    }

    public static int timeoutSeconds() {
        return getInt("timeout", 15);
    }

    public static int pollingMillis() {
        return getInt("polling", 200);
    }

    public static boolean recordVideo() {
        return getBoolean("recordVideo", false);
    }

    public static String outputDir() {
        return get("outputDir", "test-outputs");
    }

    private static boolean isBlank(String s) {
        return s == null || s.isBlank();
    }

    private static String toEnvName(String key) {
        return key.replaceAll("([a-z])([A-Z])", "$1_$2").replace('.', '_').toUpperCase();
    }
}
