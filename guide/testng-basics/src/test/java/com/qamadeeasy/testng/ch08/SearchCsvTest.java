package com.qamadeeasy.testng.ch08;

import com.qamadeeasy.testng.common.AppSession;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class SearchCsvTest {

    AppiumDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void startAndLogin() {
        driver = AppSession.start();                     // one session for all rows: faster
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        AppSession.type(driver, wait.until(ExpectedConditions.visibilityOfElementLocated(
                id("username_input"))), "qauser");
        AppSession.type(driver, driver.findElement(id("password_input")), "Pass@123");
        driver.findElement(id("login_button")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(id("search_input")));
    }

    // #region test
    @Test(dataProvider = "searchCsv", dataProviderClass = TestData.class)
    public void searchCount(String term, int expectedCount) {
        WebElement search = driver.findElement(id("search_input"));
        search.clear();
        AppSession.type(driver, search, term);
        String expected = expectedCount == 1 ? "Showing 1 product"
                : "Showing " + expectedCount + " products";
        wait.until(ExpectedConditions.textToBe(id("product_count"), expected));
        String shown = driver.findElement(id("product_count")).getText();
        System.out.println("search '" + term + "' -> " + shown);
    }
    // #endregion

    private static By id(String id) {
        return AppiumBy.accessibilityId(id);
    }

    @AfterClass
    public void stop() {
        driver.quit();
    }
}
