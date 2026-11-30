package com.qamadeeasy.learn;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.InteractsWithApps;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import java.io.File;
import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.List;

/**
 * The set-up from Chapter 5, moved into one parent class so every chapter's tests stay short.
 * The platform comes from the suite file: android.xml sets platform=android, ios.xml sets platform=ios.
 */
public abstract class LearnBase {

    protected AppiumDriver driver;
    protected WebDriverWait wait;
    protected boolean android;

    @BeforeClass(alwaysRun = true)   // alwaysRun: also when a suite runs only some groups (Chapter 10)
    @Parameters("platform")
    public void startSession(@Optional("android") String platform) throws MalformedURLException {
        android = !"ios".equalsIgnoreCase(platform);
        URL server = new URL("http://127.0.0.1:4723");
        if (android) {
            UiAutomator2Options options = new UiAutomator2Options()
                    .setDeviceName("Android Emulator")
                    .setApp(new File("apps/QAMadeEasyShop.apk").getAbsolutePath())
                    .setAppPackage("com.qamadeeasy.shop")
                    .setAppActivity(".MainActivity");
            driver = new AndroidDriver(server, options);
        } else {
            XCUITestOptions options = new XCUITestOptions()
                    .setDeviceName("iPhone 16")
                    .setApp(new File("apps/QAMadeEasyShop.app").getAbsolutePath())
                    .setWdaLaunchTimeout(Duration.ofMinutes(5));
            // Web views (Chapter 9): newer iOS versions list the page under a WebKit process, so look at all apps
            options.amend("appium:additionalWebviewBundleIds", List.of("*"));
            String udid = System.getProperty("udid");
            if (udid != null && !udid.isEmpty()) {
                options.setUdid(udid);
            }
            driver = new IOSDriver(server, options);
        }
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /** Before every test: print its name, then close and reopen the app, so each test starts on the login screen. */
    @BeforeMethod(alwaysRun = true)
    public void restartApp(Method test) {
        System.out.println("--- " + test.getName());
        ((InteractsWithApps) driver).terminateApp("com.qamadeeasy.shop");
        ((InteractsWithApps) driver).activateApp("com.qamadeeasy.shop");
    }

    @AfterClass(alwaysRun = true)
    public void endSession() {
        if (driver != null) {
            driver.quit();
        }
    }

    /** Waits until the element with this automation ID is visible, then returns it. */
    protected WebElement el(String automationId) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId(automationId)));
    }

    /** Closes the on-screen keyboard: Android has a "hide" command; on iOS we tap the keyboard's Done key. */
    protected void closeKeyboard() {
        if (android) {
            if (((AndroidDriver) driver).isKeyboardShown()) {
                ((AndroidDriver) driver).hideKeyboard();
            }
        } else if (((IOSDriver) driver).isKeyboardShown()) {
            driver.findElement(By.xpath("//XCUIElementTypeKeyboard//XCUIElementTypeButton[@name='Done' or @name='done' or @name='Return' or @name='return']")).click();
        }
    }

    /**
     * Swipes the screen up until the element is on screen (at most maxSwipes times).
     * Swiping is explained in Chapter 8; until then, just use this helper.
     */
    protected WebElement scrollTo(String automationId, int maxSwipes) {
        for (int i = 0; i < maxSwipes; i++) {
            List<WebElement> found = driver.findElements(AppiumBy.accessibilityId(automationId));
            if (!found.isEmpty() && found.get(0).isDisplayed()) {
                Rectangle r = found.get(0).getRect();
                if (r.getY() + r.getHeight() < screenHeight() * 0.85) {
                    return found.get(0);
                }
            }
            swipeUp();
        }
        return el(automationId);
    }

    protected int screenHeight() {
        return driver.manage().window().getSize().getHeight();
    }

    /** One swipe: the finger moves from 75% to 30% of the screen height, so the content moves up. */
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

    /** Logs in with the practice account and waits for the products screen. */
    protected void login() {
        el("username_input").sendKeys("qauser");
        el("password_input").sendKeys("Pass@123");
        closeKeyboard();
        el("login_button").click();
        el("product_count");
    }

    /** Logs in and opens one of the practice screens from the menu, for example "menu_forms". */
    protected void openFromMenu(String menuItemId) {
        login();
        el("menu_button").click();
        el(menuItemId).click();
    }
}
