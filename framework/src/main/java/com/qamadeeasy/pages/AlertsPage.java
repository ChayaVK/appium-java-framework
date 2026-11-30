package com.qamadeeasy.pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Native alert dialogs.
 * driver.switchTo().alert() works on both platforms:
 * accept() taps the confirming button (OK / Delete), dismiss() taps the cancelling button (Cancel).
 */
public class AlertsPage extends BasePage {

    public AlertsPage showSimpleAlert() {
        tap("simple_alert_button");
        return this;
    }

    public AlertsPage showConfirmAlert() {
        tap("confirm_alert_button");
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
        return text("alert_result");
    }

    public AlertsPage waitForResult(String expected) {
        waitForText("alert_result", expected);
        return this;
    }
}
