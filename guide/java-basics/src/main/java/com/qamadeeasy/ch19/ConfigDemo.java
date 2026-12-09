package com.qamadeeasy.ch19;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigDemo {

    public static void main(String[] args) throws IOException {
        // #region load
        Properties config = new Properties();
        try (InputStream in = ConfigDemo.class.getClassLoader()
                .getResourceAsStream("config.properties")) {
            config.load(in);
        }
        String server = config.getProperty("appiumUrl");
        String platform = config.getProperty("platform");
        int timeout = Integer.parseInt(config.getProperty("timeout"));
        String udid = config.getProperty("udid", "first device found");   // default if missing

        System.out.println("Appium server: " + server);
        System.out.println("Platform: " + platform);
        System.out.println("Timeout: " + timeout);
        System.out.println("Device: " + udid);
        // #endregion

        // #region override
        String fromCommandLine = System.getProperty("platform");     // -Dplatform=ios
        String finalPlatform = fromCommandLine != null ? fromCommandLine : platform;
        System.out.println("Platform to use: " + finalPlatform);
        // #endregion
    }
}
