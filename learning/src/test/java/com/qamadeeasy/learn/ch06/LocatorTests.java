package com.qamadeeasy.learn.ch06;

import com.qamadeeasy.learn.LearnBase;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Test;

import java.util.List;

/** The same Login button found with each kind of locator. */
public class LocatorTests extends LearnBase {

    @Test
    public void byAccessibilityId() {
        // Best choice: works on both platforms, fast, and does not change when the text changes
        WebElement button = el("login_button");
        System.out.println("accessibilityId  -> found, displayed=" + button.isDisplayed());
        Assert.assertTrue(button.isDisplayed());
    }

    @Test
    public void byId() {
        el("login_title");
        WebElement button;
        if (android) {
            // Android: resource-id. In this React Native app it is just "login_button" (no "package:id/" part),
            // so UiAutomator's resourceId() finds it; AppiumBy.id("login_button") would look for
            // "com.qamadeeasy.shop:id/login_button" and fail.
            button = driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"login_button\")"));
        } else {
            // iOS: id matches name, the same value as the accessibility id
            button = driver.findElement(AppiumBy.id("login_button"));
        }
        System.out.println("id               -> found, enabled=" + button.isEnabled());
        Assert.assertTrue(button.isEnabled());
    }

    @Test
    public void byXPathText() {
        el("login_title");
        String xpath = android
                ? "//android.widget.TextView[@text='Sign in to continue']"
                : "//XCUIElementTypeStaticText[@label='Sign in to continue']";
        WebElement subtitle = driver.findElement(AppiumBy.xpath(xpath));
        System.out.println("xpath            -> " + subtitle.getText());
        Assert.assertEquals(subtitle.getText(), "Sign in to continue");
    }

    @Test
    public void byClassNameCountsTextBoxes() {
        el("login_title");
        List<WebElement> boxes = android
                ? driver.findElements(AppiumBy.className("android.widget.EditText"))
                : driver.findElements(AppiumBy.iOSClassChain("**/XCUIElementTypeTextField"));
        List<WebElement> secure = android
                ? List.of()
                : driver.findElements(AppiumBy.iOSClassChain("**/XCUIElementTypeSecureTextField"));
        int total = boxes.size() + secure.size();
        System.out.println("text boxes       -> " + total);
        Assert.assertEquals(total, 2);
    }

    @Test
    public void byPlatformNativeLocator() {
        el("login_title");
        WebElement subtitle;
        if (android) {
            // Android: UiAutomator selector
            subtitle = driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"Sign in to continue\")"));
            System.out.println("androidUIAutomator -> " + subtitle.getText());
        } else {
            // iOS: predicate string
            subtitle = driver.findElement(AppiumBy.iOSNsPredicateString("label == 'Sign in to continue'"));
            System.out.println("iOSNsPredicateString -> " + subtitle.getText());
        }
        Assert.assertEquals(subtitle.getText(), "Sign in to continue");
    }

    @Test
    public void iosClassChain() {
        el("login_title");
        if (android) {
            throw new SkipException("iOS only: class chains are an XCUITest locator");
        }
        WebElement button = driver.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypeButton[`name == 'login_button'`]"));
        System.out.println("iOSClassChain    -> found, enabled=" + button.isEnabled());
        Assert.assertTrue(button.isEnabled());
    }

    @Test
    public void findElementsForAList() {
        login();
        // Every "Add to cart" button has an ID that starts with add_to_cart_
        List<WebElement> buttons = android
                ? driver.findElements(AppiumBy.xpath("//*[starts-with(@content-desc, 'add_to_cart_')]"))
                : driver.findElements(AppiumBy.iOSNsPredicateString("name BEGINSWITH 'add_to_cart_' AND visible == 1"));
        System.out.println("Add to cart buttons on screen -> " + buttons.size());
        Assert.assertTrue(buttons.size() >= 3, "Expected at least 3 buttons on screen");
        // findElements returns an empty list (no error) when nothing matches
        List<WebElement> none = driver.findElements(AppiumBy.accessibilityId("no_such_element"));
        System.out.println("Missing element  -> list size " + none.size());
        Assert.assertTrue(none.isEmpty());
    }
}
