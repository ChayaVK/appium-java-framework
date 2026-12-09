package com.qamadeeasy.tests;

import com.qamadeeasy.pages.AlertsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AlertTests extends BaseTest {

    private AlertsPage openAlerts() {
        return loginAsQaUser().openMenu().openAlerts();
    }

    @Test(groups = { "regression" }, description = "Accept a simple alert")
    public void acceptSimpleAlert() {
        AlertsPage alerts = openAlerts().showSimpleAlert();
        Assert.assertTrue(
            alerts.alertText().contains("This is a simple alert"),
            "Unexpected alert text"
        );
        alerts.acceptAlert().waitForResult("Simple alert closed");
        Assert.assertEquals(alerts.result(), "Simple alert closed");
    }

    @Test(groups = { "regression" }, description = "Accept a confirm alert")
    public void acceptConfirmAlert() {
        AlertsPage alerts = openAlerts().showConfirmAlert();
        Assert.assertTrue(
            alerts.alertText().contains("delete this item"),
            "Unexpected alert text"
        );
        alerts.acceptAlert().waitForResult("Item deleted");
        Assert.assertEquals(alerts.result(), "Item deleted");
    }

    @Test(groups = { "regression" }, description = "Dismiss a confirm alert")
    public void dismissConfirmAlert() {
        AlertsPage alerts = openAlerts().showConfirmAlert();
        alerts.dismissAlert().waitForResult("Delete cancelled");
        Assert.assertEquals(alerts.result(), "Delete cancelled");
    }
}
