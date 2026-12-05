package com.qamadeeasy.interview;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.InteractsWithApps;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import java.io.File;
import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.time.Duration;
import java.util.List;

/**
 * Shared set-up for the Appium Java Interview Series code.
 * Each test method is named after the episode whose on-screen code it runs, for example ep04_...
 * The platform comes from the suite file: android.xml or ios.xml.
 */
public abstract class InterviewBase {

    protected static final String APP_ID = "com.qamadeeasy.shop";
    protected AppiumDriver driver;
    protected WebDriverWait wait;
    protected boolean android;

    protected static URL serverUrl() {
        try {
            return URI.create("http://127.0.0.1:4723").toURL();
        } catch (MalformedURLException e) {
            throw new IllegalStateException(e);
        }
    }

    protected static String apk() {
        return new File("apps/QAMadeEasyShop.apk").getAbsolutePath();
    }

    protected static String iosApp() {
        return new File("apps/QAMadeEasyShop.app").getAbsolutePath();
    }

    protected static String udid() {
        return System.getProperty("udid", "");
    }

    protected static UiAutomator2Options androidOptions() {
        return new UiAutomator2Options()
                .setDeviceName("Android Emulator")
                .setApp(apk())
                .setAppPackage(APP_ID)
                .setAppActivity(".MainActivity");
    }

    protected static XCUITestOptions iosOptions() {
        XCUITestOptions options = new XCUITestOptions()
                .setDeviceName("iPhone 16")
                .setApp(iosApp())
                .setWdaLaunchTimeout(Duration.ofMinutes(5))
                .setNewCommandTimeout(Duration.ofSeconds(300));   // image matching on a CI Mac can be slow
        options.amend("appium:additionalWebviewBundleIds", List.of("*"));
        if (!udid().isEmpty()) {
            options.setUdid(udid());
        }
        return options;
    }

    @BeforeClass(alwaysRun = true)
    @Parameters("platform")
    public void startSession(@Optional("android") String platform) {
        android = !"ios".equalsIgnoreCase(platform);
        driver = android ? new AndroidDriver(serverUrl(), androidOptions()) : new IOSDriver(serverUrl(), iosOptions());
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    /** Every test starts on the login screen. */
    @BeforeMethod(alwaysRun = true)
    public void restartApp(Method test) {
        System.out.println("===== " + test.getName() + " (" + (android ? "android" : "ios") + ")");
        ((InteractsWithApps) driver).terminateApp(APP_ID);
        ((InteractsWithApps) driver).activateApp(APP_ID);
    }

    /** When a test fails, print the IDs and texts on the screen, to see what was showing. */
    @AfterMethod(alwaysRun = true)
    public void dumpOnFailure(ITestResult result) {
        if (result.isSuccess() || driver == null) return;
        try {
            dump(driver);
        } catch (Exception e) {
            System.out.println("(could not read the page source: " + e.getMessage() + ")");
        }
    }

    static void dump(org.openqa.selenium.WebDriver driver) {
        String src = driver.getPageSource();
        java.util.regex.Matcher m = java.util.regex.Pattern
                .compile("(content-desc|text|name|label|value)=\"([^\"]{1,80})\"").matcher(src);
        java.util.LinkedHashSet<String> seen = new java.util.LinkedHashSet<>();
        while (m.find() && seen.size() < 120) seen.add(m.group(1) + "=" + m.group(2));
        System.out.println("----- on screen: " + seen);
    }

    @AfterClass(alwaysRun = true)
    public void endSession() {
        if (driver != null) {
            driver.quit();
        }
    }

    protected WebElement el(String automationId) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId(automationId)));
    }

    protected void closeKeyboard() {
        if (android) {
            if (((AndroidDriver) driver).isKeyboardShown()) {
                ((AndroidDriver) driver).hideKeyboard();
            }
        } else if (((IOSDriver) driver).isKeyboardShown()) {
            driver.findElement(By.xpath("//XCUIElementTypeKeyboard//XCUIElementTypeButton[@name='Done' or @name='done' or @name='Return' or @name='return']")).click();
        }
    }

    protected void login() {
        el("username_input").sendKeys("qauser");
        el("password_input").sendKeys("Pass@123");
        closeKeyboard();
        el("login_button").click();
        el("product_count");
    }

    protected void openFromMenu(String menuItemId) {
        login();
        el("menu_button").click();
        scrollTo(menuItemId, 4).click();
    }

    protected WebElement scrollTo(String automationId, int maxSwipes) {
        for (int i = 0; i < maxSwipes; i++) {
            List<WebElement> found = driver.findElements(AppiumBy.accessibilityId(automationId));
            if (!found.isEmpty() && found.get(0).isDisplayed()) {
                var r = found.get(0).getRect();
                if (r.getY() + r.getHeight() < driver.manage().window().getSize().getHeight() * 0.85) {
                    return found.get(0);
                }
            }
            swipeUp();
        }
        return el(automationId);
    }

    protected void swipeUp() {
        Dimension size = driver.manage().window().getSize();
        int x = size.getWidth() / 2;
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1)
                .addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, (int) (size.getHeight() * 0.75)))
                .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(new Pause(finger, Duration.ofMillis(200)))
                .addAction(finger.createPointerMove(Duration.ofMillis(700), PointerInput.Origin.viewport(), x, (int) (size.getHeight() * 0.30)))
                .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(List.of(swipe));
    }
}
