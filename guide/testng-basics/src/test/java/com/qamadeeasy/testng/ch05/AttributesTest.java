package com.qamadeeasy.testng.ch05;

import org.testng.annotations.Test;

public class AttributesTest {

    // #region priority
    @Test(priority = 1, description = "Start the app")
    public void startApp() { System.out.println("1. start app"); }

    @Test(priority = 2)
    public void login() { System.out.println("2. login"); }

    @Test(priority = 3)
    public void addToCart() { System.out.println("3. add to cart"); }
    // #endregion

    // #region enabled
    @Test(enabled = false)
    public void notReadyYet() { System.out.println("never runs"); }
    // #endregion

    // #region invocation
    @Test(priority = 4, invocationCount = 3)
    public void swipeCard() { System.out.println("4. swipe card (runs 3 times)"); }
    // #endregion

    // #region timeout
    @Test(priority = 5, timeOut = 2000)
    public void mustBeQuick() throws InterruptedException {
        Thread.sleep(500);                       // finishes in time
        System.out.println("5. quick enough");
    }
    // #endregion

    // #region expected
    @Test(priority = 6, expectedExceptions = NumberFormatException.class)
    public void badPriceIsRejected() {
        Integer.parseInt("₹1,299");               // throws, which is what we expect
    }
    // #endregion
}
