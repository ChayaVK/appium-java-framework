package com.qamadeeasy.appium.ch10;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.net.URL;
import java.time.Duration;

public class AndroidWebView {

    static AndroidDriver driver;
    static WebDriverWait wait;

    static By id(String id) {
        return AppiumBy.accessibilityId(id);
    }

    static void tap(String id) {
        wait.until(ExpectedConditions.elementToBeClickable(id(id))).click();
    }

    public static void main(String[] args) throws Exception {
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName("Android Emulator")
                .setApp(new File("apps/QAMadeEasyShop.apk").getAbsolutePath());
        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(id("username_input")))
                    .sendKeys("qauser");
            driver.findElement(id("password_input")).sendKeys("Pass@123");
            driver.hideKeyboard();
            tap("login_button");
            tap("menu_button");
            tap("menu_webview");

            // 1. Start in the native context: native locators work
            String label = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    id("webview_native_label"))).getText();
            System.out.println("1. Context: " + driver.getContext() + " | " + label);

            // 2. List the contexts. The web view appears once its page has loaded
            String web = new WebDriverWait(driver, Duration.ofSeconds(30)).until(d ->
                    driver.getContextHandles().stream()
                            .filter(c -> c.startsWith("WEBVIEW")).findFirst().orElse(null));
            System.out.println("2. Contexts: " + driver.getContextHandles());

            // 3. Switch into the web view: now it is like testing a website
            driver.context(web);
            System.out.println("3. Context: " + driver.getContext()
                    + " | Page title: " + driver.getTitle());
            String heading = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("#web-title"))).getText();
            System.out.println("   Heading: " + heading);

            driver.findElement(By.cssSelector("#web-name")).sendKeys("Asha");
            driver.findElement(By.cssSelector("#greet-button")).click();
            By greeting = By.cssSelector("#greeting");
            wait.until(ExpectedConditions.textToBe(greeting, "Hello, Asha!"));
            System.out.println("   Greeting: " + driver.findElement(greeting).getText());

            // 4. Back to the native context to use the app's own controls again
            driver.context("NATIVE_APP");
            tap("back_button");
            System.out.println("4. Context: " + driver.getContext()
                    + " | Back on: " + driver.findElement(id("screen_title")).getText());
        } finally {
            driver.quit();
        }
    }
}
