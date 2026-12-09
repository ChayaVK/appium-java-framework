package com.qamadeeasy.testng.ch04;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertTest {

    @Test
    public void checkWholeOrderSummary() {
        // #region soft
        SoftAssert soft = new SoftAssert();
        soft.assertEquals("Rs.299", "Rs.299", "Subtotal");
        soft.assertEquals("Rs.49", "Free", "Delivery");   // fails, the test carries on
        soft.assertEquals("2", "1", "Cart badge");              // fails, carries on
        soft.assertEquals("Rs.348", "Rs.348", "Total");
        System.out.println("All four checks were made");
        soft.assertAll();                                 // NOW report every failure
        // #endregion
    }
}
