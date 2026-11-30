package com.qamadeeasy.pages;

import com.qamadeeasy.config.ConfigReader;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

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
     * Reads the switch state.
     * Android: from the element itself, in the "checked" attribute ("true"/"false").
     * iOS: a native switch reports "1"/"0" in its "value" attribute, but in this React Native app
     * that value is not refreshed after a tap (it stays "0"). So on iOS we check the status text
     * the app shows under the switch, which is what the user sees anyway.
     */
    public boolean isNotificationsOn() {
        if (ConfigReader.isAndroid()) {
            return "true".equals(find("notifications_switch").getAttribute("checked"));
        }
        return notificationsStatus().equals("Notifications are on");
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
