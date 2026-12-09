package com.qamadeeasy.pages;

import com.qamadeeasy.config.ConfigReader;
import java.time.Duration;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/** Text box, switch, checkbox, dropdown and a delayed message for wait practice. */
public class FormsPage extends BasePage {

    private static final String FORM_TEXT_INPUT = "form_text_input";
    private static final String TYPED_TEXT = "typed_text";
    private static final String NOTIFICATIONS_SWITCH = "notifications_switch";
    private static final String NOTIFICATIONS_STATUS = "notifications_status";
    private static final String TERMS_CHECKBOX = "terms_checkbox";
    private static final String TERMS_STATUS = "terms_status";
    private static final String CITY_DROPDOWN = "city_dropdown";
    private static final String CITY_OPTION_PREFIX = "city_option_";
    private static final String SELECTED_CITY = "selected_city";
    private static final String SUBMIT_FORM_BUTTON = "submit_form_button";
    private static final String FORM_RESULT = "form_result";
    private static final String LOAD_DATA_BUTTON = "load_data_button";
    private static final String LOADED_MESSAGE = "loaded_message";

    public FormsPage typeName(String name) {
        type(FORM_TEXT_INPUT, name);
        return this;
    }

    public String typedText() {
        return text(TYPED_TEXT);
    }

    /** Taps the switch and waits until its state has changed (the switch animates). */
    public FormsPage toggleNotifications() {
        boolean before = isNotificationsOn();
        tap(NOTIFICATIONS_SWITCH);
        stateChangedFrom(before);
        return this;
    }

    private boolean stateChangedFrom(boolean before) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(3)).until(
                d -> isNotificationsOn() != before
            );
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    /**
     * Reads the switch state.
     * Android: from the element itself, in the "checked" attribute ("true"/"false").
     * iOS: a native switch reports "1"/"0" in its "value" attribute, but in this React
     * Native app that value is not refreshed after a tap (it stays "0"). So on iOS we check
     * the status text the app shows under the switch, which is what the user sees anyway.
     */
    public boolean isNotificationsOn() {
        if (ConfigReader.isAndroid()) {
            return "true".equals(find(NOTIFICATIONS_SWITCH).getAttribute("checked"));
        }
        return notificationsStatus().equals("Notifications are on");
    }

    public String notificationsStatus() {
        return text(NOTIFICATIONS_STATUS);
    }

    public FormsPage toggleTerms() {
        tap(TERMS_CHECKBOX);
        return this;
    }

    public String termsStatus() {
        return text(TERMS_STATUS);
    }

    public FormsPage selectCity(String city) {
        tap(CITY_DROPDOWN);
        tap(CITY_OPTION_PREFIX + city);
        return this;
    }

    public String selectedCity() {
        return text(SELECTED_CITY);
    }

    public FormsPage submit() {
        scrollTo(SUBMIT_FORM_BUTTON, 4);
        tap(SUBMIT_FORM_BUTTON);
        return this;
    }

    public String result() {
        scrollTo(FORM_RESULT, 3);
        return text(FORM_RESULT);
    }

    public FormsPage tapLoadData() {
        scrollTo(LOAD_DATA_BUTTON, 5);
        tap(LOAD_DATA_BUTTON);
        return this;
    }

    /**
     * Explicit wait: waits up to 10 seconds for the message that appears after about 3
     * seconds.
     */
    public String waitForLoadedMessage() {
        WebElement message = new WebDriverWait(driver, Duration.ofSeconds(10)).until(
            ExpectedConditions.visibilityOfElementLocated(id(LOADED_MESSAGE))
        );
        return message.getText();
    }
}
