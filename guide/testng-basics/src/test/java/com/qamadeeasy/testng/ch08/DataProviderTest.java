package com.qamadeeasy.testng.ch08;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderTest {

    // #region provider
    @DataProvider(name = "deliveryFees")
    public Object[][] deliveryData() {
        return new Object[][]{
                {299, 49},          // below Rs.999: Rs.49 delivery
                {998, 49},          // one rupee short of free delivery
                {999, 0},           // exactly Rs.999: free
                {3999, 0},
        };
    }
    // #endregion

    // #region test
    @Test(dataProvider = "deliveryFees")
    public void deliveryFee(int subtotal, int expectedFee) {
        int fee = deliveryFeeFor(subtotal);
        System.out.println("subtotal " + subtotal + " -> delivery " + fee);
        Assert.assertEquals(fee, expectedFee);
    }
    // #endregion

    // the app's rule: free delivery from Rs.999, otherwise Rs.49 (empty cart: nothing)
    static int deliveryFeeFor(int subtotal) {
        return subtotal == 0 || subtotal >= 999 ? 0 : 49;
    }
}
