package com.qamadeeasy.pages;

import com.qamadeeasy.utils.Gestures;
import java.time.Duration;

/** Swipe, drag and drop, long press and double tap. */
public class GesturesPage extends BasePage {

    private static final String SWIPE_CARD = "swipe_card";
    private static final String SWIPE_RESULT = "swipe_result";
    private static final String DRAG_ITEM = "drag_item";
    private static final String DROP_ZONE = "drop_zone";
    private static final String DROP_RESULT = "drop_result";
    private static final String LONG_PRESS_BUTTON = "long_press_button";
    private static final String LONG_PRESS_RESULT = "long_press_result";
    private static final String DOUBLE_TAP_BUTTON = "double_tap_button";
    private static final String DOUBLE_TAP_RESULT = "double_tap_result";

    public GesturesPage swipeCard(String direction) {
        Gestures.swipeElement(driver, find(SWIPE_CARD), direction);
        return this;
    }

    public String swipeResult() {
        return text(SWIPE_RESULT);
    }

    public GesturesPage dragBoxToDropZone() {
        Gestures.dragAndDrop(driver, find(DRAG_ITEM), find(DROP_ZONE));
        return this;
    }

    public String dropResult() {
        return text(DROP_RESULT);
    }

    public GesturesPage longPressButton() {
        Gestures.longPress(driver, find(LONG_PRESS_BUTTON), Duration.ofMillis(1500));
        return this;
    }

    public String longPressResult() {
        return text(LONG_PRESS_RESULT);
    }

    public GesturesPage doubleTapButton() {
        Gestures.doubleTap(driver, find(DOUBLE_TAP_BUTTON));
        return this;
    }

    public String doubleTapResult() {
        return text(DOUBLE_TAP_RESULT);
    }

    /**
     * Waits until a result label shows the expected text
     * (gestures update the screen after the finger lifts).
     */
    public GesturesPage waitForResult(String resultId, String expected) {
        waitForText(resultId, expected);
        return this;
    }
}
