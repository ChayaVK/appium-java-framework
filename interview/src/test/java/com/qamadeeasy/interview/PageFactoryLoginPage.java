package com.qamadeeasy.interview;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/** Episode 43: a page object with Appium's page factory annotations (one field, both platforms). */
public class PageFactoryLoginPage {

    // --- Episode 43 code ---
    @AndroidFindBy(accessibility = "username_input")
    @iOSXCUITFindBy(accessibility = "username_input")
    private WebElement username;

    @AndroidFindBy(accessibility = "password_input")
    @iOSXCUITFindBy(accessibility = "password_input")
    private WebElement password;

    @AndroidFindBy(accessibility = "login_button")
    @iOSXCUITFindBy(accessibility = "login_button")
    private WebElement loginButton;
    // ---

    private final WebDriverWait wait;
    private final Runnable closeKeyboard;

    public PageFactoryLoginPage(AppiumDriver driver, Runnable closeKeyboard) {
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        this.closeKeyboard = closeKeyboard;
    }

    // --- Episode 43 code ---
    public void login(String user, String pass) {
        wait.until(ExpectedConditions.visibilityOf(username)).sendKeys(user);
        password.sendKeys(pass);
        closeKeyboard.run();
        loginButton.click();
    }
    // ---
}
