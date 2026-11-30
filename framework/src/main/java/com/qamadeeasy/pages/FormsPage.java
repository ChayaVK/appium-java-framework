package com.qamadeeasy.pages;

import com.qamadeeasy.config.ConfigReader;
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

    public FormsPage toggleNotifications() {
        tap("notifications_switch");
        return this;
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
