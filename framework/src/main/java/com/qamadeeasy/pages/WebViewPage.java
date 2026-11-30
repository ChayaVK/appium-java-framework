package com.qamadeeasy.pages;

import io.appium.java_client.remote.SupportsContextSwitching;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.Set;

/**
 * A hybrid screen: native text at the top, a web page below.
 * Native elements are found in the NATIVE_APP context; web elements need the WEBVIEW context.
 */
public class WebViewPage extends BasePage {

    private SupportsContextSwitching contexts() {
        return (SupportsContextSwitching) driver;
    }

    public String nativeLabel() {
        return text("webview_native_label");
    }

    /** All contexts Appium can see, for example [NATIVE_APP, WEBVIEW_com.qamadeeasy.shop]. */
    public Set<String> availableContexts() {
        return contexts().getContextHandles();
    }

    /** Waits until the web view is ready, then switches into it. */
    public WebViewPage switchToWebView() {
        String webContext = wait.until(d -> contexts().getContextHandles().stream()
                .filter(c -> c.startsWith("WEBVIEW"))
                .findFirst()
                .orElse(null));
        contexts().context(webContext);
        return this;
    }

    public WebViewPage switchToNative() {
        contexts().context("NATIVE_APP");
        return this;
    }

    public String currentContext() {
        return contexts().getContext();
    }

    // Inside the web view, normal Selenium locators work, just like on a website.
    public String webTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("web-title"))).getText();
    }

    public WebViewPage greet(String name) {
        driver.findElement(By.id("web-name")).sendKeys(name);
        driver.findElement(By.id("greet-button")).click();
        return this;
    }

    public String greeting() {
        wait.until(d -> !d.findElement(By.id("greeting")).getText().isEmpty());
        return driver.findElement(By.id("greeting")).getText();
    }
}
