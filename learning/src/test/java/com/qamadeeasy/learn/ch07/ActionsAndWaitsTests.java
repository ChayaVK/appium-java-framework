package com.qamadeeasy.learn.ch07;

import com.qamadeeasy.learn.LearnBase;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class ActionsAndWaitsTests extends LearnBase {

    @Test
    public void readTextAndState() {
        WebElement title = el("login_title");
        WebElement loginButton = el("login_button");
        System.out.println("Title text: " + title.getText());
        System.out.println("Login button displayed: " + loginButton.isDisplayed());
        System.out.println("Login button enabled: " + loginButton.isEnabled());
        Assert.assertEquals(title.getText(), "QAMadeEasy Shop");
        Assert.assertTrue(loginButton.isEnabled());
    }

    @Test
    public void readAttributes() {
        WebElement loginButton = el("login_button");
        if (android) {
            // Android: the automation ID is stored in content-desc
            System.out.println("content-desc: " + loginButton.getAttribute("content-desc"));
            System.out.println("class: " + loginButton.getAttribute("class"));
            Assert.assertEquals(loginButton.getAttribute("content-desc"), "login_button");
        } else {
            // iOS: the automation ID is stored in name
            System.out.println("name: " + loginButton.getAttribute("name"));
            System.out.println("type: " + loginButton.getAttribute("type"));
            Assert.assertEquals(loginButton.getAttribute("name"), "login_button");
        }
    }

    @Test
    public void wrongPasswordShowsError() {
        el("username_input").sendKeys("qauser");
        el("password_input").sendKeys("wrong");
        closeKeyboard();
        el("login_button").click();
        String error = el("login_error").getText();
        System.out.println("Error shown: " + error);
        Assert.assertEquals(error, "Invalid username or password");
    }

    @Test
    public void typeClearAndTypeAgain() {
        openFromMenu("menu_forms");
        WebElement box = el("form_text_input");
        box.sendKeys("Asha");
        closeKeyboard();
        System.out.println("After typing Asha: " + el("typed_text").getText());
        Assert.assertEquals(el("typed_text").getText(), "You typed: Asha");

        box.clear();
        box.sendKeys("Ravi");
        closeKeyboard();
        System.out.println("After clear and Ravi: " + el("typed_text").getText());
        Assert.assertEquals(el("typed_text").getText(), "You typed: Ravi");
    }

    @Test
    public void showPasswordToggle() {
        System.out.println("Before: " + el("password_visibility").getText());
        el("show_password_toggle").click();
        System.out.println("After tap: " + el("password_visibility").getText());
        Assert.assertEquals(el("password_visibility").getText(), "Password is visible");
    }

    @Test
    public void explicitWaitForDelayedMessage() {
        openFromMenu("menu_forms");
        scrollTo("load_data_button", 5).click();
        long start = System.currentTimeMillis();
        // The message appears about 3 seconds after the tap. Wait up to 10 seconds for it.
        WebElement message = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("loaded_message")));
        long waited = (System.currentTimeMillis() - start) / 1000;
        System.out.println("Message: " + message.getText() + " (appeared after about " + waited + " s)");
        Assert.assertEquals(message.getText(), "Data loaded successfully");
    }
}
