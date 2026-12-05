package com.qamadeeasy.interview;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.InteractsWithApps;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.appmanagement.ApplicationState;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Test;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import static org.openqa.selenium.interactions.PointerInput.Kind.TOUCH;
import static org.openqa.selenium.interactions.PointerInput.MouseButton.LEFT;
import static org.openqa.selenium.interactions.PointerInput.Origin.viewport;
import static java.time.Duration.ZERO;

/** Module 3: the code shown in Episodes 27 to 33. */
public class AppiumBasicsTests extends InterviewBase {

    /** Episode 27: accessibility id first; native locators when there is no ID. */
    @Test
    public void ep27_locators() {
        el("login_title");   // wait until the login screen has loaded
        // --- Episode 27 code ---
        WebElement login = driver.findElement(AppiumBy.accessibilityId("login_button"));
        // ---
        Assert.assertTrue(login.isDisplayed());

        WebElement byNative = android
                // --- Episode 27 code (Android) ---
                ? driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"Login\")"))
                // --- Episode 27 code (iOS) ---
                : driver.findElement(AppiumBy.iOSNsPredicateString("label == 'Login'"));
        Assert.assertTrue(byNative.isDisplayed());
        System.out.println("accessibility id and native locator both found the Login button");
    }

    /** Episode 28: scroll to an element that is off screen. */
    @Test
    public void ep28_scrollToElement() {
        openFromMenu("menu_long_list");
        WebElement item;
        if (android) {
            // --- Episode 28 code (Android) ---
            item = driver.findElement(AppiumBy.androidUIAutomator(
                    "new UiScrollable(new UiSelector().scrollable(true))"
                    + ".scrollIntoView(new UiSelector()"
                    + ".description(\"list_item_40\"))"));
            // ---
        } else {
            String listId = ((RemoteWebElement) el("long_list")).getId();
            for (int i = 0; i < 10 && !isShown("list_item_40"); i++) {
                // --- Episode 28 code (iOS) ---
                driver.executeScript("mobile: scroll",
                        Map.of("elementId", listId, "direction", "down"));
                // ---
            }
            item = el("list_item_40");
        }
        Assert.assertTrue(item.isDisplayed());
        Assert.assertEquals(item.getText(), "Item 40");
        System.out.println("Scrolled to: " + item.getText());
    }

    private boolean isShown(String id) {
        List<WebElement> found = driver.findElements(AppiumBy.accessibilityId(id));
        return !found.isEmpty() && found.get(0).isDisplayed();
    }

    /** Episode 29: a long press with W3C actions, and the same with the driver's mobile command. */
    @Test
    public void ep29_longPress() {
        openFromMenu("menu_gestures");
        WebElement button = el("long_press_button");
        Point c = button.getRect().getPoint().moveBy(button.getSize().getWidth() / 2, button.getSize().getHeight() / 2);
        int x = c.getX(), y = c.getY();

        // --- Episode 29 code: W3C actions ---
        PointerInput finger = new PointerInput(TOUCH, "finger");
        Sequence press = new Sequence(finger, 1)
            .addAction(finger.createPointerMove(ZERO, viewport(), x, y))
            .addAction(finger.createPointerDown(LEFT.asArg()))
            .addAction(new Pause(finger, Duration.ofMillis(1500)))
            .addAction(finger.createPointerUp(LEFT.asArg()));
        driver.perform(List.of(press));
        // ---
        wait.until(ExpectedConditions.textToBe(AppiumBy.accessibilityId("long_press_result"), "Long pressed"));
        System.out.println("W3C long press: " + el("long_press_result").getText());

        // Same gesture with the driver's own mobile command
        ((InteractsWithApps) driver).terminateApp(APP_ID);
        ((InteractsWithApps) driver).activateApp(APP_ID);
        openFromMenu("menu_gestures");
        String id = ((RemoteWebElement) el("long_press_button")).getId();
        if (android) {
            // --- Episode 29 code (Android mobile command) ---
            driver.executeScript("mobile: longClickGesture",
                    Map.of("elementId", id, "duration", 1500));
        } else {
            // --- iOS mobile command (duration in seconds) ---
            driver.executeScript("mobile: touchAndHold",
                    Map.of("elementId", id, "duration", 1.5));
        }
        wait.until(ExpectedConditions.textToBe(AppiumBy.accessibilityId("long_press_result"), "Long pressed"));
        System.out.println("Mobile command long press: " + el("long_press_result").getText());
    }

    /** Episode 30: wait for the alert, then accept it. */
    @Test
    public void ep30_waitForAlert() {
        openFromMenu("menu_alerts");
        el("simple_alert_button").click();
        // --- Episode 30 code ---
        wait.until(ExpectedConditions.alertIsPresent()).accept();
        // ---
        wait.until(ExpectedConditions.textToBe(AppiumBy.accessibilityId("alert_result"), "Simple alert closed"));
        System.out.println("Alert result: " + el("alert_result").getText());

        // Switching to the alert, as described for iOS
        el("confirm_alert_button").click();
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.dismiss();
        wait.until(ExpectedConditions.textToBe(AppiumBy.accessibilityId("alert_result"), "Delete cancelled"));
        System.out.println("Alert result: " + el("alert_result").getText());
    }

    /** Episode 31: read a toast on Android; on iOS the app shows its own banner. */
    @Test
    public void ep31_toastMessage() {
        openFromMenu("menu_practice");
        el("toast_add_button").click();
        String toast;
        if (android) {
            // --- Episode 31 code ---
            toast = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//android.widget.Toast"))).getText();
            Assert.assertEquals(toast, "Added to cart");
            // ---
        } else {
            toast = el("toast_banner").getText();
            Assert.assertTrue(toast.contains("Added to cart"), toast);
        }
        Assert.assertEquals(el("practice_cart_count").getText(), "Cart: 1");
        System.out.println("Toast: " + toast + " | " + el("practice_cart_count").getText());
    }

    /** Episode 32: date pickers. iOS wheels take the value with sendKeys; Android taps the calendar. */
    @Test
    public void ep32_datePicker() {
        openFromMenu("menu_practice");
        // A date relative to today: the 14th of next month
        LocalDate target = LocalDate.now().plusMonths(1).withDayOfMonth(14);
        String month = target.getMonth().getDisplayName(java.time.format.TextStyle.FULL, Locale.ENGLISH);
        String day = String.valueOf(target.getDayOfMonth());
        String year = String.valueOf(target.getYear());
        el("pick_date_button").click();

        if (!android) {
            // --- Episode 32 code (iOS) ---
            List<WebElement> wheels = driver.findElements(
                    AppiumBy.className("XCUIElementTypePickerWheel"));
            wheels.get(0).sendKeys(month);
            wheels.get(1).sendKeys(day);
            wheels.get(2).sendKeys(year);
            // ---
            for (WebElement w : wheels) System.out.println("wheel value: " + w.getAttribute("value"));
            el("date_done_button").click();
        } else {
            String label = target.format(DateTimeFormatter.ofPattern("dd MMMM yyyy", Locale.ENGLISH));
            wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.id("android:id/button1")));
            // --- Episode 32 code (Android) ---
            driver.findElement(AppiumBy.accessibilityId("Next month")).click();
            driver.findElement(AppiumBy.accessibilityId(label)).click();
            driver.findElement(AppiumBy.id("android:id/button1")).click();
            // ---
        }
        String expected = day + " " + month + " " + year;
        wait.until(ExpectedConditions.textToBe(AppiumBy.accessibilityId("selected_date"), expected));
        System.out.println("Selected date: " + el("selected_date").getText());
    }

    /** Episode 33: install, activate, terminate, clear data, switch apps, and read the app state. */
    @Test
    public void ep33_appManagement() {
        InteractsWithApps apps = (InteractsWithApps) driver;
        login();
        // --- Episode 33 code ---
        apps.installApp(android ? apk() : iosApp());        // installs the new build over the old one
        apps.activateApp(APP_ID);
        apps.terminateApp(APP_ID);
        boolean there = apps.isAppInstalled(APP_ID);
        // ---
        Assert.assertTrue(there);
        Assert.assertEquals(apps.queryAppState(APP_ID), ApplicationState.NOT_RUNNING);
        System.out.println("Installed: " + there + ", state after terminate: " + apps.queryAppState(APP_ID));

        if (android) {
            // --- Episode 33 code (Android): clear the app's data ---
            driver.executeScript("mobile: clearApp",
                    Map.of("appId", "com.qamadeeasy.shop"));
            // ---
            apps.activateApp(APP_ID);
            el("username_input");   // data cleared: back on the login screen

            // --- Episode 33 code: switch to another app and back ---
            String other = apps.isAppInstalled("com.google.android.apps.messaging")
                    ? "com.google.android.apps.messaging" : "com.android.settings";
            apps.activateApp(other);
            apps.activateApp("com.qamadeeasy.shop");
            // ---
            System.out.println("Switched to " + other + " and back");
        } else {
            apps.activateApp(APP_ID);
            apps.activateApp("com.apple.Preferences");
            apps.activateApp(APP_ID);
        }
        Assert.assertEquals(apps.queryAppState(APP_ID), ApplicationState.RUNNING_IN_FOREGROUND);
        el("username_input");
        System.out.println("State after switching back: " + apps.queryAppState(APP_ID));
    }
}
