package com.qamadeeasy.appium.ch07;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.net.URL;
import java.time.Duration;
import java.util.List;

public class FingerActions {

    static AndroidDriver driver;
    static WebDriverWait wait;

    static By id(String id) {
        return AppiumBy.accessibilityId(id);
    }

    static WebElement find(String id) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(id(id)));
    }

    static void tap(String id) {
        wait.until(ExpectedConditions.elementToBeClickable(id(id))).click();
    }

    static Point centre(WebElement element) {
        Rectangle r = element.getRect();
        return new Point(r.x + r.width / 2, r.y + r.height / 2);
    }

    /** Put a finger down at 'from', hold it for 'hold', move to 'to' in 'move', lift it. */
    static void press(Point from, Duration hold, Point to, Duration move) {
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence steps = new Sequence(finger, 1)
                .addAction(finger.createPointerMove(Duration.ZERO,
                        PointerInput.Origin.viewport(), from.x, from.y))
                .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(new Pause(finger, hold))
                .addAction(finger.createPointerMove(move,
                        PointerInput.Origin.viewport(), to.x, to.y))
                .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(List.of(steps));
    }

    public static void main(String[] args) throws Exception {
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName("Android Emulator")
                .setApp(new File("apps/QAMadeEasyShop.apk").getAbsolutePath());
        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            find("username_input").sendKeys("qauser");
            find("password_input").sendKeys("Pass@123");
            driver.hideKeyboard();
            tap("login_button");
            tap("menu_button");
            tap("menu_gestures");

            // 1. Swipe right: start left of centre, move 400 pixels to the right
            Point card = centre(find("swipe_card"));
            press(new Point(card.x - 200, card.y), Duration.ZERO,
                    new Point(card.x + 200, card.y), Duration.ofMillis(500));
            System.out.println("1. Swipe right  -> " + find("swipe_result").getText());

            // 2. A swipe that is too short: only 60 pixels
            press(new Point(card.x, card.y), Duration.ZERO,
                    new Point(card.x + 60, card.y), Duration.ofMillis(300));
            System.out.println("2. Short swipe  -> " + find("swipe_result").getText());

            // 3. Long press: finger down, hold 1 second, lift in the same place
            Point hold = centre(find("long_press_button"));
            press(hold, Duration.ofSeconds(1), hold, Duration.ZERO);
            System.out.println("3. Long press   -> " + find("long_press_result").getText());

            // 4. Drag and drop: press the box, then move it slowly onto the zone
            press(centre(find("drag_item")), Duration.ofMillis(300),
                    centre(find("drop_zone")), Duration.ofSeconds(1));
            System.out.println("4. Drag to zone -> " + find("drop_result").getText());
        } finally {
            driver.quit();
        }
    }
}
