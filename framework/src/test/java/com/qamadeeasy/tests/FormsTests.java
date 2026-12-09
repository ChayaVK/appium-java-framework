package com.qamadeeasy.tests;

import com.qamadeeasy.pages.FormsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FormsTests extends BaseTest {

    private FormsPage openForms() {
        return loginAsQaUser().openMenu().openForms();
    }

    @Test(groups = { "regression" }, description = "Typed text appears below the text box")
    public void typeIntoTextBox() {
        FormsPage forms = openForms().typeName("Asha");
        Assert.assertEquals(forms.typedText(), "You typed: Asha");
    }

    @Test(groups = { "regression" }, description = "Switch turns notifications on")
    public void toggleSwitch() {
        FormsPage forms = openForms();
        Assert.assertFalse(forms.isNotificationsOn());
        forms.toggleNotifications();
        Assert.assertTrue(forms.isNotificationsOn(), "Switch did not turn on");
        Assert.assertEquals(forms.notificationsStatus(), "Notifications are on");
    }

    @Test(
        groups = { "regression" },
        description = "Checkbox and dropdown values are submitted"
    )
    public void submitCompleteForm() {
        FormsPage forms = openForms()
            .typeName("Ravi")
            .toggleNotifications()
            .toggleTerms()
            .selectCity("Pune");
        Assert.assertEquals(forms.termsStatus(), "Terms accepted");
        Assert.assertEquals(forms.selectedCity(), "Selected city: Pune");
        forms.submit();
        Assert.assertEquals(
            forms.result(),
            "Submitted: name=Ravi, notifications=on, terms=accepted, city=Pune"
        );
    }

    @Test(
        groups = { "regression" },
        description = "Explicit wait handles a message that appears after 3 seconds"
    )
    public void waitForDelayedMessage() {
        FormsPage forms = openForms().tapLoadData();
        Assert.assertEquals(forms.waitForLoadedMessage(), "Data loaded successfully");
    }
}
