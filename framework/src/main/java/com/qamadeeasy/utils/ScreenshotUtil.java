package com.qamadeeasy.utils;

import com.qamadeeasy.driver.DriverManager;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

/** Takes screenshots of the device screen. */
public final class ScreenshotUtil {

    private ScreenshotUtil() {}

    /** Screenshot as Base64 text, which the HTML report can embed directly. */
    public static String asBase64() {
        return ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(
            OutputType.BASE64
        );
    }

    /** Saves a PNG in the screenshots folder and returns its path. */
    public static Path saveAsFile(String testName) {
        try {
            byte[] png = ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(
                OutputType.BYTES
            );
            Path folder = Path.of("screenshots");
            Files.createDirectories(folder);
            String stamp = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")
            );
            Path file = folder.resolve(testName + "_" + stamp + ".png");
            Files.write(file, png);
            return file;
        } catch (IOException e) {
            throw new IllegalStateException("Could not save screenshot", e);
        }
    }
}
