package com.qamadeeasy.pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Native alert dialogs.
 * driver.switchTo().alert() works on both platforms:
 * accept() taps the confirming button (OK / Delete),
 * dismiss() taps the cancelling button (Cancel).
 */
public class AlertsPage extends BasePage {

    private static final String SIMPLE_ALERT_BUTTON = "simple_alert_button";
    private static final String CONFIRM_ALERT_BUTTON = "confirm_alert_button";
    private static final String ALERT_RESULT = "alert_result";

    public AlertsPage showSimpleAlert() {
        tap(SIMPLE_ALERT_BUTTON);
        return this;
    }

    public AlertsPage showConfirmAlert() {
        tap(CONFIRM_ALERT_BUTTON);
        return this;
    }

    /** Waits for an alert and returns its text. */
    public String alertText() {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        return alert.getText();
    }

    public AlertsPage acceptAlert() {
        wait.until(ExpectedConditions.alertIsPresent()).accept();
        return this;
    }

    public AlertsPage dismissAlert() {
        wait.until(ExpectedConditions.alertIsPresent()).dismiss();
        return this;
    }

    public String result() {
        return text(ALERT_RESULT);
    }

    public AlertsPage waitForResult(String expected) {
        waitForText(ALERT_RESULT, expected);
        return this;
    }
}
