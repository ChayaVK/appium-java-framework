package com.qamadeeasy.pages;

import io.appium.java_client.remote.SupportsContextSwitching;
import java.time.Duration;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * A hybrid screen: native text at the top, a web page below.
 * Native elements are found in the NATIVE_APP context;
 * web elements need the WEBVIEW context.
 */
public class WebViewPage extends BasePage {

    private static final String WEBVIEW_NATIVE_LABEL = "webview_native_label";

    private SupportsContextSwitching contexts() {
        return (SupportsContextSwitching) driver;
    }

    public String nativeLabel() {
        return text(WEBVIEW_NATIVE_LABEL);
    }

    /**
     * All contexts Appium can see, for example [NATIVE_APP, WEBVIEW_com.qamadeeasy.shop].
     */
    public Set<String> availableContexts() {
        return contexts().getContextHandles();
    }

    /** Waits until the web view is ready, then switches into it. */
    public WebViewPage switchToWebView() {
        // The web view context can take a few seconds to appear, especially on iOS, so
        // allow up to 30 seconds
        String webContext = new WebDriverWait(driver, Duration.ofSeconds(30)).until(d ->
            contexts()
                .getContextHandles()
                .stream()
                .filter(c -> c.startsWith("WEBVIEW"))
                .findFirst()
                .orElse(null)
        );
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

    // Inside the web view, web locators work, just like on a website.
    // Use CSS selectors (or XPath): "#web-title" means "the element whose id is web-title".
    // On Android, By.id("web-title") is rejected inside a web view with "invalid locator",
    // because the browser driver there accepts only CSS, XPath, link text and tag name.
    public String webTitle() {
        return wait
            .until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#web-title"))
            )
            .getText();
    }

    public WebViewPage greet(String name) {
        driver.findElement(By.cssSelector("#web-name")).sendKeys(name);
        driver.findElement(By.cssSelector("#greet-button")).click();
        return this;
    }

    public String greeting() {
        wait.until(d -> !d.findElement(By.cssSelector("#greeting")).getText().isEmpty());
        return driver.findElement(By.cssSelector("#greeting")).getText();
    }
}
