package com.qamadeeasy.testng.ch07;

import org.testng.annotations.Test;

public class GroupsTest {

    // #region groups
    @Test(groups = {"smoke", "regression"})
    public void login() { System.out.println("login          [smoke, regression]"); }

    @Test(groups = "smoke")
    public void searchProduct() { System.out.println("searchProduct  [smoke]"); }

    @Test(groups = "regression")
    public void sortByPrice() { System.out.println("sortByPrice    [regression]"); }

    @Test(groups = {"regression", "slow"})
    public void placeOrder() { System.out.println("placeOrder     [regression, slow]"); }

    @Test(groups = "broken")
    public void webViewGreeting() { System.out.println("webViewGreeting [broken]"); }
    // #endregion
}
