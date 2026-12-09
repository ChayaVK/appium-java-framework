package com.qamadeeasy.tests;

import com.qamadeeasy.pages.WebViewPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WebViewTests extends BaseTest {

    @Test(
        groups = { "smoke", "regression" },
        description = "Switch into the web view, use the page, switch back"
    )
    public void webViewContextSwitch() {
        WebViewPage web = loginAsQaUser().openMenu().openWebView();
        Assert.assertEquals(web.nativeLabel(), "Native text above the web view");
        web.switchToWebView();
        Assert.assertTrue(
            web.currentContext().startsWith("WEBVIEW"),
            "Not in the web view context"
        );
        Assert.assertEquals(web.webTitle(), "Welcome to the web view");
        web.greet("Asha");
        Assert.assertEquals(web.greeting(), "Hello, Asha!");
        web.switchToNative();
        Assert.assertEquals(web.nativeLabel(), "Native text above the web view");
    }
}
