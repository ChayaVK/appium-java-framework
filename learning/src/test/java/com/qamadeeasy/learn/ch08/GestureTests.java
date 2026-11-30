package com.qamadeeasy.learn.ch08;

import com.qamadeeasy.learn.LearnBase;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.Point;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;
import java.util.Map;

/** Touch gestures with W3C Actions: a finger goes down, moves, pauses and lifts. */
public class GestureTests extends LearnBase {

    private Point centre(WebElement element) {
        Rectangle r = element.getRect();
        return new Point(r.getX() + r.getWidth() / 2, r.getY() + r.getHeight() / 2);
    }

    /** Moves one finger from one point to another. */
    private void swipe(Point from, Point to, Duration duration) {
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1)
                .addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), from.getX(), from.getY()))
                .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(new Pause(finger, Duration.ofMillis(200)))
                .addAction(finger.createPointerMove(duration, PointerInput.Origin.viewport(), to.getX(), to.getY()))
                .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(List.of(swipe));
    }

    /**
     * True if the element is on the screen now. iOS lists elements that are scrolled out of view too
     * (with visible = false), so "found" is not enough: it must also be displayed.
     */
    private boolean onScreen(String id) {
        List<WebElement> found = driver.findElements(AppiumBy.accessibilityId(id));
        return !found.isEmpty() && found.get(0).isDisplayed();
    }

    /** Waits until a result label shows the expected text, then returns it. */
    private String resultOf(String id, String expected) {
        wait.until(ExpectedConditions.textToBe(AppiumBy.accessibilityId(id), expected));
        return el(id).getText();
    }

    @Test
    public void swipeLeftOnCard() {
        openFromMenu("menu_gestures");
        Rectangle card = el("swipe_card").getRect();
        int y = card.getY() + card.getHeight() / 2;
        Point right = new Point(card.getX() + (int) (card.getWidth() * 0.85), y);
        Point left = new Point(card.getX() + (int) (card.getWidth() * 0.15), y);
        swipe(right, left, Duration.ofMillis(600));
        String result = resultOf("swipe_result", "Swiped left");
        System.out.println("Swipe result: " + result);
        Assert.assertEquals(result, "Swiped left");
    }

    @Test
    public void longPress() {
        openFromMenu("menu_gestures");
        Point p = centre(el("long_press_button"));
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence press = new Sequence(finger, 1)
                .addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), p.getX(), p.getY()))
                .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(new Pause(finger, Duration.ofMillis(1500)))   // hold for 1.5 seconds
                .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(List.of(press));
        String result = resultOf("long_press_result", "Long pressed");
        System.out.println("Long press result: " + result);
        Assert.assertEquals(result, "Long pressed");
    }

    @Test
    public void doubleTap() {
        openFromMenu("menu_gestures");
        Point p = centre(el("double_tap_button"));
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence taps = new Sequence(finger, 1)
                .addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), p.getX(), p.getY()))
                .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(new Pause(finger, Duration.ofMillis(80)))
                .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(new Pause(finger, Duration.ofMillis(120)))
                .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(new Pause(finger, Duration.ofMillis(80)))
                .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(List.of(taps));
        String result = resultOf("double_tap_result", "Double tapped");
        System.out.println("Double tap result: " + result);
        Assert.assertEquals(result, "Double tapped");
    }

    @Test
    public void dragAndDrop() {
        openFromMenu("menu_gestures");
        Point from = centre(el("drag_item"));
        Point to = centre(el("drop_zone"));
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence drag = new Sequence(finger, 1)
                .addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), from.getX(), from.getY()))
                .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(new Pause(finger, Duration.ofMillis(400)))   // pick it up
                .addAction(finger.createPointerMove(Duration.ofMillis(1200), PointerInput.Origin.viewport(), to.getX(), to.getY()))
                .addAction(new Pause(finger, Duration.ofMillis(300)))
                .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(List.of(drag));
        String result = resultOf("drop_result", "Dropped in the zone");
        System.out.println("Drop result: " + result);
        Assert.assertEquals(result, "Dropped in the zone");
    }

    @Test
    public void longPressWithMobileCommand() {
        openFromMenu("menu_gestures");
        String id = ((RemoteWebElement) el("long_press_button")).getId();
        if (android) {
            driver.executeScript("mobile: longClickGesture", Map.of("elementId", id, "duration", 1500));
        } else {
            driver.executeScript("mobile: touchAndHold", Map.of("elementId", id, "duration", 1.5));
        }
        String result = resultOf("long_press_result", "Long pressed");
        System.out.println("Long press with a mobile: command: " + result);
        Assert.assertEquals(result, "Long pressed");
    }

    @Test
    public void scrollBySwipingToTheEnd() {
        openFromMenu("menu_long_list");
        int swipes = 0;
        while (!onScreen("end_of_list") && swipes < 25) {
            swipeUp();
            swipes++;
        }
        String end = el("end_of_list").getText();
        System.out.println("Reached '" + end + "' after " + swipes + " swipes");
        Assert.assertEquals(end, "You reached the end of the list");
    }

    @Test
    public void scrollNatively() {
        openFromMenu("menu_long_list");
        WebElement row;
        if (android) {
            // Android: UiScrollable scrolls the list until the row with this content-desc appears
            row = driver.findElement(AppiumBy.androidUIAutomator(
                    "new UiScrollable(new UiSelector().scrollable(true))"
                            + ".scrollIntoView(new UiSelector().description(\"list_item_40\"))"));
        } else {
            // iOS: "mobile: scroll" scrolls the list one screen at a time
            String listId = ((RemoteWebElement) el("long_list")).getId();
            for (int i = 0; i < 15 && !onScreen("list_item_40"); i++) {
                driver.executeScript("mobile: scroll", Map.of("elementId", listId, "direction", "down"));
            }
            row = el("list_item_40");
        }
        System.out.println("Found row: " + row.getText());
        Assert.assertEquals(row.getText(), "Item 40");
    }
}
