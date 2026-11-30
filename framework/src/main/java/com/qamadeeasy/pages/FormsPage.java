package com.qamadeeasy.pages;

import com.qamadeeasy.config.ConfigReader;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Map;

/** Text box, switch, checkbox, dropdown and a delayed message for wait practice. */
public class FormsPage extends BasePage {

    public FormsPage typeName(String name) {
        type("form_text_input", name);
        return this;
    }

    public String typedText() {
        return text("typed_text");
    }

    /**
     * Taps the switch and waits until its state has changed (the switch animates).
     * On iOS a tap in the middle of a switch is sometimes ignored, so if nothing changed,
     * tap again near the switch's right edge with the "mobile: tap" command.
     */
    public FormsPage toggleNotifications() {
        boolean before = isNotificationsOn();
        tap("notifications_switch");
        if (stateChangedFrom(before)) {
            return this;
        }
        if (!ConfigReader.isAndroid()) {
            WebElement toggle = find("notifications_switch");
            driver.executeScript("mobile: tap", Map.of(
                    "elementId", ((RemoteWebElement) toggle).getId(),
                    "x", toggle.getSize().getWidth() - 10,
                    "y", toggle.getSize().getHeight() / 2));
            stateChangedFrom(before);
        }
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
        return "1".equals(toggle.getAttribute("value"));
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
