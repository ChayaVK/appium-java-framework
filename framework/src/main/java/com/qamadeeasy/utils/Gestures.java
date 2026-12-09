package com.qamadeeasy.utils;

import io.appium.java_client.AppiumDriver;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebElement;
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

    /** Moves one finger from one point to another, taking the given time. */
    public static void swipe(AppiumDriver driver, Point from, Point to, Duration duration) {
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1)
            .addAction(
                finger.createPointerMove(
                    Duration.ZERO,
                    PointerInput.Origin.viewport(),
                    from.getX(),
                    from.getY()
                )
            )
            .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
            .addAction(new Pause(finger, Duration.ofMillis(200)))
            .addAction(
                finger.createPointerMove(
                    duration,
                    PointerInput.Origin.viewport(),
                    to.getX(),
                    to.getY()
                )
            )
            .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(List.of(swipe));
    }

    /** Swipes across an element to the left or right, using most of its width. */
    public static void swipeElement(
        AppiumDriver driver,
        WebElement element,
        String direction
    ) {
        Rectangle r = element.getRect();
        int y = r.getY() + r.getHeight() / 2;
        int left = r.getX() + (int) (r.getWidth() * 0.15);
        int right = r.getX() + (int) (r.getWidth() * 0.85);
        if ("left".equalsIgnoreCase(direction)) {
            swipe(driver, new Point(right, y), new Point(left, y), Duration.ofMillis(600));
        } else {
            swipe(driver, new Point(left, y), new Point(right, y), Duration.ofMillis(600));
        }
    }

    /**
     * Scrolls down to show what is below: one swipe with the finger moving up the screen.
     */
    public static void scrollDown(AppiumDriver driver) {
        Dimension size = driver.manage().window().getSize();
        int x = size.getWidth() / 2;
        Point from = new Point(x, (int) (size.getHeight() * 0.75));
        Point to = new Point(x, (int) (size.getHeight() * 0.30));
        swipe(driver, from, to, Duration.ofMillis(700));
    }

    /**
     * Scrolls back up to show what is above: one swipe with the finger moving down the
     * screen.
     */
    public static void scrollUp(AppiumDriver driver) {
        Dimension size = driver.manage().window().getSize();
        int x = size.getWidth() / 2;
        Point from = new Point(x, (int) (size.getHeight() * 0.35));
        Point to = new Point(x, (int) (size.getHeight() * 0.75));
        swipe(driver, from, to, Duration.ofMillis(700));
    }

    /** Presses and holds on an element. */
    public static void longPress(AppiumDriver driver, WebElement element, Duration hold) {
        Point p = centre(element);
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence press = new Sequence(finger, 1)
            .addAction(
                finger.createPointerMove(
                    Duration.ZERO,
                    PointerInput.Origin.viewport(),
                    p.getX(),
                    p.getY()
                )
            )
            .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
            .addAction(new Pause(finger, hold))
            .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(List.of(press));
    }

    /** Taps an element twice, quickly. */
    public static void doubleTap(AppiumDriver driver, WebElement element) {
        Point p = centre(element);
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence taps = new Sequence(finger, 1)
            .addAction(
                finger.createPointerMove(
                    Duration.ZERO,
                    PointerInput.Origin.viewport(),
                    p.getX(),
                    p.getY()
                )
            )
            .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
            .addAction(new Pause(finger, Duration.ofMillis(80)))
            .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()))
            .addAction(new Pause(finger, Duration.ofMillis(120)))
            .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
            .addAction(new Pause(finger, Duration.ofMillis(80)))
            .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(List.of(taps));
    }

    /** Picks up one element and drops it on another. */
    public static void dragAndDrop(
        AppiumDriver driver,
        WebElement source,
        WebElement target
    ) {
        Point from = centre(source);
        Point to = centre(target);
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence drag = new Sequence(finger, 1)
            .addAction(
                finger.createPointerMove(
                    Duration.ZERO,
                    PointerInput.Origin.viewport(),
                    from.getX(),
                    from.getY()
                )
            )
            .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
            .addAction(new Pause(finger, Duration.ofMillis(400)))
            .addAction(
                finger.createPointerMove(
                    Duration.ofMillis(1200),
                    PointerInput.Origin.viewport(),
                    to.getX(),
                    to.getY()
                )
            )
            .addAction(new Pause(finger, Duration.ofMillis(300)))
            .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(List.of(drag));
    }
}
