package com.qamadeeasy.testng.ch11;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

// #region cart
public class CartTests extends BaseTest {

    private void addToCart(String searchTerm, int productId) {
        type("search_input", searchTerm);
        tap("add_to_cart_" + productId);
    }

    @Test(groups = {"smoke", "regression"})
    public void badgeCountsItems() {
        loginAsQaUser();
        addToCart("stand", 4);
        addToCart("cable", 6);
        Assert.assertEquals(waitFor("cart_badge").getText(), "2");
    }

    @Test(groups = "regression", description = "Below Rs.999 the delivery fee is Rs.49")
    public void smallOrderPaysDelivery() {
        loginAsQaUser();
        addToCart("stand", 4);                          // Phone Stand, Rs.299
        tap("cart_button");
        SoftAssert soft = new SoftAssert();
        soft.assertEquals(rupees(waitFor("cart_subtotal").getText()), 299, "Subtotal");
        soft.assertEquals(waitFor("cart_delivery").getText(), "₹49", "Delivery");
        soft.assertEquals(rupees(waitFor("cart_total").getText()), 348, "Total");
        soft.assertAll();
    }

    @Test(groups = "regression", description = "From Rs.999 delivery is free")
    public void bigOrderGetsFreeDelivery() {
        loginAsQaUser();
        addToCart("watch", 2);                          // Smart Watch, Rs.3,999
        tap("cart_button");
        Assert.assertEquals(waitFor("cart_delivery").getText(), "Free");
        Assert.assertEquals(waitFor("cart_total").getText(), "₹3,999");
    }
}
// #endregion
