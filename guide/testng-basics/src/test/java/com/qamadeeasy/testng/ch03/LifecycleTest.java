package com.qamadeeasy.testng.ch03;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class LifecycleTest {

    @BeforeSuite
    public void beforeSuite() {
        System.out.println("@BeforeSuite   - once, before everything (start a report)");
    }

    @BeforeTest
    public void beforeTest() {
        System.out.println("@BeforeTest    - before each <test> in testng.xml");
    }

    @BeforeClass
    public void beforeClass() {
        System.out.println("@BeforeClass   - once, before the first test in this class");
    }

    @BeforeMethod
    public void beforeMethod() {
        System.out.println("  @BeforeMethod - before EVERY test (start the session)");
    }

    @Test
    public void testA() {
        System.out.println("    @Test testA");
    }

    @Test
    public void testB() {
        System.out.println("    @Test testB");
    }

    @AfterMethod
    public void afterMethod() {
        System.out.println("  @AfterMethod  - after EVERY test (driver.quit())");
    }

    @AfterClass
    public void afterClass() {
        System.out.println("@AfterClass    - once, after the last test in this class");
    }

    @AfterTest
    public void afterTest() {
        System.out.println("@AfterTest     - after each <test> in testng.xml");
    }

    @AfterSuite
    public void afterSuite() {
        System.out.println("@AfterSuite    - once, after everything (save the report)");
    }
}
