package com.qamadeeasy.tests;

import com.qamadeeasy.driver.DriverManager;
import com.qamadeeasy.pages.LoginPage;
import com.qamadeeasy.pages.MenuPage;
import com.qamadeeasy.pages.ProductsPage;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import org.testng.Assert;
import org.testng.annotations.Test;

public class NavigationTests extends BaseTest {

    @Test(
        groups = { "regression" },
        description = "Menu shows the user's name and the app version"
    )
    public void menuAndAbout() {
        MenuPage menu = loginAsQaUser().openMenu();
        Assert.assertEquals(menu.welcomeText(), "Hello, QA User");
        Assert.assertEquals(menu.openAboutAndReadVersion(), "Version 1.0.0");
    }

    @Test(
        groups = { "smoke", "regression" },
        description = "Logout returns to the login screen"
    )
    public void logoutReturnsToLogin() {
        LoginPage login = loginAsQaUser().openMenu().logout();
        Assert.assertTrue(login.isOpen(), "Login screen not shown after logout");
    }

    @Test(
        groups = { "regression" },
        description = "Android only: the hardware Back key goes back one screen"
    )
    public void androidBackKey() {
        runOnlyOn("android");
        loginAsQaUser().openMenu();
        ((AndroidDriver) DriverManager.getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
        Assert.assertTrue(
            new ProductsPage().isOpen(),
            "Back key did not return to the products screen"
        );
    }
}
