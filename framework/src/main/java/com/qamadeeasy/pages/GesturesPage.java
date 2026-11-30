package com.qamadeeasy.pages;

import com.qamadeeasy.utils.Gestures;

import java.time.Duration;

/** Swipe, drag and drop, long press and double tap. */
public class GesturesPage extends BasePage {

    public GesturesPage swipeCard(String direction) {
        Gestures.swipeElement(driver, find("swipe_card"), direction);
        return this;
    }

    public String swipeResult() {
        return text("swipe_result");
    }

    public GesturesPage dragBoxToDropZone() {
        Gestures.dragAndDrop(driver, find("drag_item"), find("drop_zone"));
        return this;
    }

    public String dropResult() {
        return text("drop_result");
    }

    public GesturesPage longPressButton() {
        Gestures.longPress(driver, find("long_press_button"), Duration.ofMillis(1500));
        return this;
    }

    public String longPressResult() {
        return text("long_press_result");
    }

    public GesturesPage doubleTapButton() {
        Gestures.doubleTap(driver, find("double_tap_button"));
        return this;
    }

    public String doubleTapResult() {
        return text("double_tap_result");
    }

    /** Waits until a result label shows the expected text (gestures update the screen after the finger lifts). */
    public GesturesPage waitForResult(String resultId, String expected) {
        waitForText(resultId, expected);
        return this;
    }
}
