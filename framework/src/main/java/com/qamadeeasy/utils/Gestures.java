package com.qamadeeasy.utils;

import io.appium.java_client.AppiumDriver;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Interaction;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

/**
 * Touch gestures built with W3C Actions, the standard way to describe finger movements.
 * The same code works on Android and iOS: a "finger" goes down, moves, waits and lifts.
 */
public final class Gestures {

    private Gestures() {}

    /** Centre point of an element on the screen. */
    public static Point centre(WebElement element) {
        Rectangle r = element.getRect();
        return new Point(r.getX() + r.getWidth() / 2, r.getY() + r.getHeight() / 2);
    }

    // #region helpers
    private static PointerInput finger() {
        return new PointerInput(PointerInput.Kind.TOUCH, "finger");
    }

    /** The finger moves to a point on the screen, taking the given time. */
    private static Interaction moveTo(PointerInput finger, Duration time, Point p) {
        PointerInput.Origin screen = PointerInput.Origin.viewport();
        return finger.createPointerMove(time, screen, p.getX(), p.getY());
    }

    private static Interaction down(PointerInput finger) {
        return finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg());
    }

    private static Interaction up(PointerInput finger) {
        return finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg());
    }

    private static Pause pause(PointerInput finger, long millis) {
        return new Pause(finger, Duration.ofMillis(millis));
    }
    // #endregion

    // #region swipe
    /** Moves one finger from one point to another, taking the given time. */
    public static void swipe(AppiumDriver driver, Point from, Point to, Duration duration) {
        PointerInput finger = finger();
        Sequence swipe = new Sequence(finger, 1)
            .addAction(moveTo(finger, Duration.ZERO, from)) // finger above the start point
            .addAction(down(finger))                        // touch the screen
            .addAction(pause(finger, 200))
            .addAction(moveTo(finger, duration, to))        // slide to the end point
            .addAction(up(finger));                         // lift the finger
        driver.perform(List.of(swipe));
    }
    // #endregion

    /** Swipes across an element to the left or right, using most of its width. */
    public static void swipeElement(AppiumDriver driver, WebElement element, String side) {
        Rectangle r = element.getRect();
        int y = r.getY() + r.getHeight() / 2;
        int left = r.getX() + (int) (r.getWidth() * 0.15);
        int right = r.getX() + (int) (r.getWidth() * 0.85);
        if ("left".equalsIgnoreCase(side)) {
            swipe(driver, new Point(right, y), new Point(left, y), Duration.ofMillis(600));
        } else {
            swipe(driver, new Point(left, y), new Point(right, y), Duration.ofMillis(600));
        }
    }

    // #region scroll
    /** Scrolls down to show what is below: the finger moves up the screen. */
    public static void scrollDown(AppiumDriver driver) {
        Dimension size = driver.manage().window().getSize();
        int x = size.getWidth() / 2;
        Point from = new Point(x, (int) (size.getHeight() * 0.75));
        Point to = new Point(x, (int) (size.getHeight() * 0.30));
        swipe(driver, from, to, Duration.ofMillis(700));
    }

    /** Scrolls back up to show what is above: the finger moves down the screen. */
    public static void scrollUp(AppiumDriver driver) {
        Dimension size = driver.manage().window().getSize();
        int x = size.getWidth() / 2;
        Point from = new Point(x, (int) (size.getHeight() * 0.35));
        Point to = new Point(x, (int) (size.getHeight() * 0.75));
        swipe(driver, from, to, Duration.ofMillis(700));
    }
    // #endregion

    /** Presses and holds on an element. */
    public static void longPress(AppiumDriver driver, WebElement element, Duration hold) {
        PointerInput finger = finger();
        Sequence press = new Sequence(finger, 1)
            .addAction(moveTo(finger, Duration.ZERO, centre(element)))
            .addAction(down(finger))
            .addAction(new Pause(finger, hold))
            .addAction(up(finger));
        driver.perform(List.of(press));
    }

    /** Taps an element twice, quickly. */
    public static void doubleTap(AppiumDriver driver, WebElement element) {
        PointerInput finger = finger();
        Sequence taps = new Sequence(finger, 1)
            .addAction(moveTo(finger, Duration.ZERO, centre(element)))
            .addAction(down(finger))
            .addAction(pause(finger, 80))
            .addAction(up(finger))
            .addAction(pause(finger, 120))
            .addAction(down(finger))
            .addAction(pause(finger, 80))
            .addAction(up(finger));
        driver.perform(List.of(taps));
    }

    /** Picks up one element and drops it on another. */
    public static void dragAndDrop(AppiumDriver driver, WebElement from, WebElement to) {
        PointerInput finger = finger();
        Sequence drag = new Sequence(finger, 1)
            .addAction(moveTo(finger, Duration.ZERO, centre(from)))
            .addAction(down(finger))
            .addAction(pause(finger, 400))
            .addAction(moveTo(finger, Duration.ofMillis(1200), centre(to)))
            .addAction(pause(finger, 300))
            .addAction(up(finger));
        driver.perform(List.of(drag));
    }
}
