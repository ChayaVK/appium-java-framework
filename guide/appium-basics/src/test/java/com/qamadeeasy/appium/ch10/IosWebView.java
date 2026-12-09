package com.qamadeeasy.appium.ch10;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.net.URL;
import java.time.Duration;
import java.util.List;

public class IosWebView {

    static IOSDriver driver;
    static WebDriverWait wait;

    static By id(String id) {
        return AppiumBy.accessibilityId(id);
    }

    static void tap(String id) {
        wait.until(ExpectedConditions.elementToBeClickable(id(id))).click();
    }

    public static void main(String[] args) throws Exception {
        XCUITestOptions options = new XCUITestOptions()
                .setDeviceName("iPhone 16")
                .setApp(new File("apps/QAMadeEasyShop.app").getAbsolutePath());
        // Give Appium more time to find the web page, and look at every app's pages
        options.amend("appium:webviewConnectTimeout", 20000);
        options.amend("appium:additionalWebviewBundleIds", List.of("*"));
        driver = new IOSDriver(new URL("http://127.0.0.1:4723"), options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(id("username_input")))
                    .sendKeys("qauser");
            driver.findElement(id("password_input")).sendKeys("Pass@123\n");
            tap("login_button");
            tap("menu_button");
            tap("menu_webview");
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    id("webview_native_label")));

            String web = new WebDriverWait(driver, Duration.ofSeconds(30)).until(d ->
                    driver.getContextHandles().stream()
                            .filter(c -> c.startsWith("WEBVIEW")).findFirst().orElse(null));
            System.out.println("1. Contexts: " + driver.getContextHandles());

            driver.context(web);
            String heading = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("#web-title"))).getText();
            System.out.println("2. In the web view: " + heading);
            driver.findElement(By.cssSelector("#web-name")).sendKeys("Asha");
            driver.findElement(By.cssSelector("#greet-button")).click();
            By greeting = By.cssSelector("#greeting");
            wait.until(ExpectedConditions.textToBe(greeting, "Hello, Asha!"));
            System.out.println("   Greeting: " + driver.findElement(greeting).getText());

            driver.context("NATIVE_APP");
            tap("back_button");
            System.out.println("3. Back in " + driver.getContext() + ": "
                    + driver.findElement(id("screen_title")).getText());
        } finally {
            driver.quit();
        }
    }
}
