package com.qamadeeasy.pages;

import com.qamadeeasy.config.ConfigReader;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/** Text box, switch, checkbox, dropdown and a delayed message for wait practice. */
public class FormsPage extends BasePage {

    public FormsPage typeName(String name) {
        type("form_text_input", name);
        return this;
    }

    public String typedText() {
        return text("typed_text");
    }

    /** Taps the switch and waits until its state has changed (the switch animates). */
    public FormsPage toggleNotifications() {
        boolean before = isNotificationsOn();
        tap("notifications_switch");
        stateChangedFrom(before);
        return this;
    }

    private boolean stateChangedFrom(boolean before) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(3)).until(d -> isNotificationsOn() != before);
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    /**
     * Reads the switch state from the element itself.
     * Android reports it in the "checked" attribute ("true"/"false");
     * iOS reports it in the "value" attribute ("1"/"0").
     */
    public boolean isNotificationsOn() {
        WebElement toggle = find("notifications_switch");
        if (ConfigReader.isAndroid()) {
            return "true".equals(toggle.getAttribute("checked"));
        }
        // In a React Native app the ID can sit on a wrapper around the iOS switch,
        // so read the value from the XCUIElementTypeSwitch inside it when there is one.
        List<WebElement> inner = toggle.findElements(AppiumBy.className("XCUIElementTypeSwitch"));
        WebElement sw = inner.isEmpty() ? toggle : inner.get(0);
        return "1".equals(sw.getAttribute("value"));
    }

    public String notificationsStatus() {
        return text("notifications_status");
    }

    public FormsPage toggleTerms() {
        tap("terms_checkbox");
        return this;
    }

    public String termsStatus() {
        return text("terms_status");
    }

    public FormsPage selectCity(String city) {
        tap("city_dropdown");
        tap("city_option_" + city);
        return this;
    }

    public String selectedCity() {
        return text("selected_city");
    }

    public FormsPage submit() {
        scrollTo("submit_form_button", 4);
        tap("submit_form_button");
        return this;
    }

    public String result() {
        scrollTo("form_result", 3);
        return text("form_result");
    }

    public FormsPage tapLoadData() {
        scrollTo("load_data_button", 5);
        tap("load_data_button");
        return this;
    }

    /** Explicit wait: waits up to 10 seconds for the message that appears after about 3 seconds. */
    public String waitForLoadedMessage() {
        WebElement message = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(id("loaded_message")));
        return message.getText();
    }
}
