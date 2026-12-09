package com.qamadeeasy.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/**
 * Reads settings from config.properties.
 * A value passed on the command line (-Dkey=value) or in an environment variable
 * wins over the file, so the same project can run on Android, iOS, another device
 * or a cloud device farm without editing code.
 */
public final class ConfigReader {

    private static final Properties PROPS = new Properties();
    // Values set for one test thread only, for example a different device in a parallel run
    private static final ThreadLocal<Map<String, String>> THREAD_VALUES =
        ThreadLocal.withInitial(HashMap::new);

    static {
        try (
            InputStream in = ConfigReader.class
                .getClassLoader()
                .getResourceAsStream("config.properties")
        ) {
            if (in == null) {
                throw new IllegalStateException(
                    "config.properties was not found in src/test/resources"
                );
            }
            PROPS.load(in);
        } catch (IOException e) {
            throw new IllegalStateException("Could not read config.properties", e);
        }
    }

    private ConfigReader() {}

    /**
     * Returns the value for a key. Order of priority:
     * 1. a value set for this test thread (from testng.xml parameters in a parallel run),
     * 2. the command line (-Dkey=value),
     * 3. an environment variable: appium.url is read from APPIUM_URL,
     * 4. config.properties,
     * 5. "" if the key is missing everywhere.
     */
    public static String get(String key) {
        String fromThread = THREAD_VALUES.get().get(key);
        if (fromThread != null && !fromThread.isBlank()) {
            return fromThread.trim();
        }
        String fromCommandLine = System.getProperty(key);
        if (fromCommandLine != null && !fromCommandLine.isBlank()) {
            return fromCommandLine.trim();
        }
        String fromEnvironment = System.getenv(key.toUpperCase().replace('.', '_'));
        if (fromEnvironment != null && !fromEnvironment.isBlank()) {
            return fromEnvironment.trim();
        }
        return PROPS.getProperty(key, "").trim();
    }

    /** Sets a value for the current test thread only. */
    public static void setForThisThread(String key, String value) {
        if (value != null && !value.isBlank()) {
            THREAD_VALUES.get().put(key, value);
        }
    }

    public static void clearThisThread() {
        THREAD_VALUES.remove();
    }

    public static int getInt(String key) {
        return Integer.parseInt(get(key));
    }

    /** "android" or "ios", always in lower case. */
    public static String platform() {
        return get("platform").toLowerCase();
    }

    public static boolean isAndroid() {
        return "android".equals(platform());
    }

    public static boolean isIOS() {
        return "ios".equals(platform());
    }
}
