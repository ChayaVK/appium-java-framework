package com.qamadeeasy.testng.ch08;

import com.qamadeeasy.testng.common.AppSession;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginDataTest {

    AppiumDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void start() {
        driver = AppSession.start();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // #region use
    @Test(dataProvider = "logins", dataProviderClass = TestData.class)
    public void login(String username, String password, String expectedText) {
        AppSession.type(driver, wait.until(ExpectedConditions.visibilityOfElementLocated(
                id("username_input"))), username);
        AppSession.type(driver, driver.findElement(id("password_input")), password);
        driver.findElement(id("login_button")).click();

        // success shows the product count; a problem shows the login error
        String resultId = expectedText.startsWith("Showing") ? "product_count"
                : "login_error";
        String shown = wait.until(ExpectedConditions.visibilityOfElementLocated(
                id(resultId))).getText();
        System.out.println("[" + username + "] / " + password + " -> " + shown);
        Assert.assertEquals(shown, expectedText);
    }
    // #endregion

    private static By id(String id) {
        return AppiumBy.accessibilityId(id);
    }

    @AfterMethod
    public void stop() {
        driver.quit();
    }
}
