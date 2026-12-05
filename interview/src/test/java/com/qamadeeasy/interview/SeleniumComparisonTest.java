package com.qamadeeasy.interview;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

/** Episode 23: the Selenium side of the comparison, in desktop Chrome. */
public class SeleniumComparisonTest {

    @Test
    public void ep23_seleniumSession() {
        ChromeOptions chrome = new ChromeOptions().addArguments("--headless=new");   // no screen on the CI machine
        // --- Episode 23 code (Selenium) ---
        WebDriver driver = new ChromeDriver(chrome);
        driver.get("https://example.com");
        // ---
        try {
            System.out.println("Selenium opened: " + driver.getTitle());
            Assert.assertEquals(driver.getTitle(), "Example Domain");
        } finally {
            driver.quit();
        }
    }
}
