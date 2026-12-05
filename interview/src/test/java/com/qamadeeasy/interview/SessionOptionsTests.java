package com.qamadeeasy.interview;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.net.URI;
import java.net.URL;
import java.time.Duration;

/** Episodes 14, 23, 26, 30 and 35: each test starts its own session with different options. */
public class SessionOptionsTests {

    private boolean android;
    private AppiumDriver driver;

    @BeforeClass(alwaysRun = true)
    @Parameters("platform")
    public void platform(@Optional("android") String platform) {
        android = !"ios".equalsIgnoreCase(platform);
    }

    @AfterMethod(alwaysRun = true)
    public void quit() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    private void loginTitleIsShown() {
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("login_title")));
    }

    /** Episode 23: starting an Appium session in Java. */
    @Test
    public void ep23_startSession() throws Exception {
        if (!android) throw new SkipException("Episode 23 shows the Android session");
        // --- Episode 23 code ---
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName("Pixel 7")
                .setApp(InterviewBase.apk());   // in the video: "/apps/shop.apk"
        AndroidDriver driver = new AndroidDriver(
                URI.create("http://127.0.0.1:4723").toURL(), options);
        // ---
        this.driver = driver;
        loginTitleIsShown();
        System.out.println("Session started: " + driver.getSessionId());
    }

    /** Episode 26: the capabilities used most, with noReset. */
    @Test
    public void ep26_capabilities() throws Exception {
        if (!android) throw new SkipException("Episode 26 shows the Android options");
        String udid = System.getProperty("udid", "emulator-5554");
        URL serverUrl = URI.create("http://127.0.0.1:4723").toURL();
        // --- Episode 26 code ---
        UiAutomator2Options options = new UiAutomator2Options()
                .setUdid(udid)                    // "emulator-5554"
                .setAppPackage("com.qamadeeasy.shop")
                .setAppActivity(".MainActivity")
                .setNoReset(true)
                .setNewCommandTimeout(Duration.ofSeconds(120));
        // ---
        driver = new AndroidDriver(serverUrl, options);
        new WebDriverWait(driver, Duration.ofSeconds(30)).until(d -> !d.findElements(AppiumBy.accessibilityId("login_title")).isEmpty()
                || !d.findElements(AppiumBy.accessibilityId("product_count")).isEmpty());
        System.out.println("noReset session on " + udid + " started");
    }

    /** Episode 14: start the app in Hindi (India). */
    @Test
    public void ep14_languageAndLocale() {
        if (!android) throw new SkipException("Episode 14 shows the Android options");
        UiAutomator2Options options = InterviewBase.androidOptions();
        // --- Episode 14 code ---
        options.setLanguage("hi");
        options.setLocale("IN");
        // ---
        driver = new AndroidDriver(InterviewBase.serverUrl(), options);
        loginTitleIsShown();
        Object info = driver.executeScript("mobile: deviceInfo");
        String locale = String.valueOf(((java.util.Map<?, ?>) info).get("locale"));
        System.out.println("Device locale during the session: " + locale);
        driver.quit();
        // Put the emulator back to English (US) for the other tests
        driver = new AndroidDriver(InterviewBase.serverUrl(), InterviewBase.androidOptions().setLanguage("en").setLocale("US"));
        Assert.assertTrue(locale.startsWith("hi"), locale);
    }

    /** Episode 30: stop permission pop-ups with capabilities. */
    @Test
    public void ep30_autoPermissions() {
        if (android) {
            UiAutomator2Options androidOptions = InterviewBase.androidOptions();
            // --- Episode 30 code ---
            androidOptions.setAutoGrantPermissions(true);  // Android
            // ---
            driver = new AndroidDriver(InterviewBase.serverUrl(), androidOptions);
        } else {
            XCUITestOptions iosOptions = InterviewBase.iosOptions();
            // --- Episode 30 code ---
            iosOptions.setAutoAcceptAlerts(true);           // iOS
            // ---
            driver = new IOSDriver(InterviewBase.serverUrl(), iosOptions);
        }
        loginTitleIsShown();
        System.out.println("Session with automatic permissions / alerts started");
    }

    /** Episode 35: a website in the phone's own browser. */
    @Test
    public void ep35_mobileBrowser() {
        if (android) {
            // --- Episode 35 code ---
            UiAutomator2Options options = new UiAutomator2Options()
                    .withBrowserName("Chrome");
            AndroidDriver driver = new AndroidDriver(InterviewBase.serverUrl(), options);
            driver.get("https://example.com");
            // ---
            this.driver = driver;
        } else {
            XCUITestOptions options = new XCUITestOptions().withBrowserName("Safari").setWdaLaunchTimeout(Duration.ofMinutes(5));
            if (!InterviewBase.udid().isEmpty()) options.setUdid(InterviewBase.udid());
            driver = new IOSDriver(InterviewBase.serverUrl(), options);
            driver.get("https://example.com");
        }
        String heading;
        try {
            heading = new WebDriverWait(driver, Duration.ofSeconds(30))
                    .until(ExpectedConditions.visibilityOfElementLocated(org.openqa.selenium.By.cssSelector("h1"))).getText();
        } catch (RuntimeException e) {
            System.out.println("URL: " + driver.getCurrentUrl() + " | title: " + driver.getTitle());
            String src = driver.getPageSource();
            System.out.println(src.substring(0, Math.min(2000, src.length())));
            throw e;
        }
        System.out.println("Page heading in the mobile browser: " + heading);
        Assert.assertEquals(heading, "Example Domain");
    }
}
