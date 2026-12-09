package com.qamadeeasy.tests;

import com.qamadeeasy.pages.GesturesPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class GestureTests extends BaseTest {

    private GesturesPage openGestures() {
        return loginAsQaUser().openMenu().openGestures();
    }

    @Test(groups = { "regression" }, description = "Swipe left on the card")
    public void swipeLeft() {
        GesturesPage gestures = openGestures()
            .swipeCard("left")
            .waitForResult("swipe_result", "Swiped left");
        Assert.assertEquals(gestures.swipeResult(), "Swiped left");
    }

    @Test(groups = { "regression" }, description = "Swipe right on the card")
    public void swipeRight() {
        GesturesPage gestures = openGestures()
            .swipeCard("right")
            .waitForResult("swipe_result", "Swiped right");
        Assert.assertEquals(gestures.swipeResult(), "Swiped right");
    }

    @Test(groups = { "regression" }, description = "Drag the box into the drop zone")
    public void dragAndDrop() {
        GesturesPage gestures = openGestures()
            .dragBoxToDropZone()
            .waitForResult("drop_result", "Dropped in the zone");
        Assert.assertEquals(gestures.dropResult(), "Dropped in the zone");
    }

    @Test(groups = { "regression" }, description = "Long press on the button")
    public void longPress() {
        GesturesPage gestures = openGestures()
            .longPressButton()
            .waitForResult("long_press_result", "Long pressed");
        Assert.assertEquals(gestures.longPressResult(), "Long pressed");
    }

    @Test(groups = { "regression" }, description = "Double tap on the button")
    public void doubleTap() {
        GesturesPage gestures = openGestures()
            .doubleTapButton()
            .waitForResult("double_tap_result", "Double tapped");
        Assert.assertEquals(gestures.doubleTapResult(), "Double tapped");
    }
}
