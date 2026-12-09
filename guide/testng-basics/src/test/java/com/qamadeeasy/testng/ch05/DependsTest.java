package com.qamadeeasy.testng.ch05;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DependsTest {

    // #region depends
    @Test
    public void login() {
        System.out.println("login: FAILS");
        Assert.fail("Login button not found");
    }

    @Test(dependsOnMethods = "login")
    public void addToCart() {
        System.out.println("addToCart: never runs, it is SKIPPED");
    }

    @Test(dependsOnMethods = "login", alwaysRun = true)
    public void cleanUpCart() {
        System.out.println("cleanUpCart: runs anyway because alwaysRun = true");
    }

    @Test
    public void aboutScreenWorks() {
        System.out.println("aboutScreen: independent, runs normally");
    }
    // #endregion
}
