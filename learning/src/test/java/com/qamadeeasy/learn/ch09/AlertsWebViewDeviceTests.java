package com.qamadeeasy.learn.ch09;

import com.qamadeeasy.learn.LearnBase;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.InteractsWithApps;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.appmanagement.ApplicationState;
import io.appium.java_client.remote.SupportsContextSwitching;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Test;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Set;

public class AlertsWebViewDeviceTests extends LearnBase {

    private static final String APP_ID = "com.qamadeeasy.shop";

    @Test
    public void acceptSimpleAlert() {
        openFromMenu("menu_alerts");
        el("simple_alert_button").click();
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        System.out.println("Alert text: " + alert.getText());
        alert.accept();
        wait.until(ExpectedConditions.textToBe(AppiumBy.accessibilityId("alert_result"), "Simple alert closed"));
        System.out.println("Result: " + el("alert_result").getText());
    }

    @Test
    public void dismissConfirmAlert() {
        openFromMenu("menu_alerts");
        el("confirm_alert_button").click();
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        System.out.println("Alert text: " + alert.getText());
        alert.dismiss();   // taps Cancel
        wait.until(ExpectedConditions.textToBe(AppiumBy.accessibilityId("alert_result"), "Delete cancelled"));
        System.out.println("Result: " + el("alert_result").getText());
    }

    @Test
    public void switchIntoTheWebView() {
        openFromMenu("menu_webview");
        SupportsContextSwitching contexts = (SupportsContextSwitching) driver;
        System.out.println("Native label: " + el("webview_native_label").getText());

        // The web view's context appears when the page has loaded; allow up to 30 seconds
        String web = new WebDriverWait(driver, Duration.ofSeconds(30)).until(d -> contexts.getContextHandles().stream()
                .filter(c -> c.startsWith("WEBVIEW")).findFirst().orElse(null));
        Set<String> all = contexts.getContextHandles();
        System.out.println("Contexts: " + all);

        contexts.context(web);
        // Inside the web view, use web locators: CSS selectors work on both platforms
        System.out.println("Web title: " + driver.findElement(By.cssSelector("#web-title")).getText());
        driver.findElement(By.cssSelector("#web-name")).sendKeys("Asha");
        driver.findElement(By.cssSelector("#greet-button")).click();
        String greeting = driver.findElement(By.cssSelector("#greeting")).getText();
        System.out.println("Greeting: " + greeting);
        Assert.assertEquals(greeting, "Hello, Asha!");

        contexts.context("NATIVE_APP");   // back to the native part of the app
        Assert.assertEquals(el("webview_native_label").getText(), "Native text above the web view");
    }

    @Test
    public void backgroundAndAppState() {
        el("login_title");
        InteractsWithApps apps = (InteractsWithApps) driver;
        System.out.println("State before: " + apps.queryAppState(APP_ID));
        apps.runAppInBackground(Duration.ofSeconds(3));   // home screen for 3 seconds, then back
        System.out.println("State after background: " + apps.queryAppState(APP_ID));
        Assert.assertEquals(apps.queryAppState(APP_ID), ApplicationState.RUNNING_IN_FOREGROUND);

        apps.terminateApp(APP_ID);
        System.out.println("State after terminate: " + apps.queryAppState(APP_ID));
        Assert.assertEquals(apps.queryAppState(APP_ID), ApplicationState.NOT_RUNNING);
        apps.activateApp(APP_ID);
        Assert.assertEquals(el("login_title").getText(), "QAMadeEasy Shop");
    }

    @Test
    public void androidBackKey() {
        if (!android) {
            throw new SkipException("Android only: iPhones have no Back key");
        }
        login();
        el("menu_button").click();
        el("welcome_text");
        ((AndroidDriver) driver).pressKey(new KeyEvent(AndroidKey.BACK));
        System.out.println("After Back: " + el("product_count").getText());
    }

    @Test
    public void screenshotAndPageSource() throws Exception {
        el("login_title");
        File png = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        Path saved = Path.of("screenshots", "login.png");
        Files.createDirectories(saved.getParent());
        Files.copy(png.toPath(), saved, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
        System.out.println("Screenshot saved: " + saved + " (" + Files.size(saved) + " bytes)");

        String source = driver.getPageSource();
        System.out.println("Page source length: " + source.length() + " characters");
        Assert.assertTrue(source.contains("login_button"));
    }
}
