package com.qamadeeasy.testng.ch04;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class HardAssertTest {

    @Test
    public void allTheAsserts() {
        // #region asserts
        String count = "Showing 10 products";
        int cartBadge = 2;
        boolean errorShown = false;
        String error = null;
        List<String> sorted = List.of("Audio", "Computer", "Wearables");

        Assert.assertEquals(count, "Showing 10 products");          // equal
        Assert.assertNotEquals(cartBadge, 0);                       // not equal
        Assert.assertTrue(count.startsWith("Showing"));             // must be true
        Assert.assertFalse(errorShown);                             // must be false
        Assert.assertNull(error);                                   // must be null
        Assert.assertNotNull(count);                                // must not be null
        Assert.assertEquals(sorted, List.of("Audio", "Computer", "Wearables")); // order too
        Assert.assertEquals(19.99 + 0.01, 20.0, 0.001);             // decimals: tolerance
        System.out.println("Every assert passed");
        // #endregion
    }

    @Test
    public void stopsAtFirstFailure() {
        // #region stops
        System.out.println("Checking the cart screen...");
        Assert.assertEquals("Rs.299", "Rs.299", "Subtotal");
        Assert.assertEquals("Rs.49", "Free", "Delivery");  // fails here, the test stops
        System.out.println("This line never runs");
        Assert.assertEquals("Rs.348", "Rs.348", "Total");
        // #endregion
    }

    @Test
    public void failOnPurpose() {
        // #region fail
        String status = "Cancelled";
        if (!status.equals("Placed") && !status.equals("Shipped")) {
            Assert.fail("Unexpected order status: " + status);
        }
        // #endregion
    }
}
