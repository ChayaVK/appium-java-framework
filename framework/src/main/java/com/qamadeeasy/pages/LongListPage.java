package com.qamadeeasy.pages;

import com.qamadeeasy.config.ConfigReader;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;

import java.util.Map;

/** A list of 50 rows, for scrolling practice. */
public class LongListPage extends BasePage {

    public boolean isOpen() {
        return isVisible("list_item_1", 10);
    }

    /** Cross-platform: swipes until the row is on screen. */
    public String scrollToItemBySwiping(int number) {
        return scrollTo("list_item_" + number, 15).getText();
    }

    /**
     * Platform-native scrolling, which is faster than swiping in a loop.
     * Android: UiScrollable asks UiAutomator2 to scroll the list until the row appears.
     * iOS: the "mobile: scroll" command asks XCUITest to scroll the list, one screen at a time.
     */
    public String scrollToItemNatively(int number) {
        String rowId = "list_item_" + number;
        if (ConfigReader.isAndroid()) {
            WebElement row = driver.findElement(AppiumBy.androidUIAutomator(
                    "new UiScrollable(new UiSelector().scrollable(true))"
                            + ".scrollIntoView(new UiSelector().description(\"" + rowId + "\"))"));
            return row.getText();
        }
        // iOS: "mobile: scroll" scrolls the list one screen in the given direction; repeat until the row is visible.
        WebElement list = find("long_list");
        for (int i = 0; i < 15 && !isVisible(rowId, 1); i++) {
            driver.executeScript("mobile: scroll", Map.of("elementId", ((RemoteWebElement) list).getId(), "direction", "down"));
        }
        return find(rowId).getText();
    }

    public String endOfListMessage() {
        return scrollTo("end_of_list", 25).getText();
    }
}
