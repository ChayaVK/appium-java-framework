package com.qamadeeasy.tests;

import com.qamadeeasy.pages.CartPage;
import com.qamadeeasy.pages.ProductDetailsPage;
import com.qamadeeasy.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTests extends BaseTest {

    @Test(
        groups = { "smoke", "regression" },
        description = "Adding a product updates the cart badge"
    )
    public void addToCartUpdatesBadge() {
        ProductsPage products = loginAsQaUser();
        Assert.assertFalse(
            products.cartBadgeShown(),
            "Badge should not show for an empty cart"
        );
        products.addToCart(1);
        Assert.assertEquals(products.cartBadge(), "1");
        Assert.assertTrue(products.isInCart(1), "Button did not change to Remove");
    }

    @Test(groups = { "regression" }, description = "Small orders pay a delivery fee")
    public void deliveryFeeBelowFreeLimit() {
        CartPage cart = loginAsQaUser().addToCart(6).openCart();
        Assert.assertEquals(cart.itemName(6), "USB-C Cable");
        Assert.assertEquals(cart.subtotal(), "₹199");
        Assert.assertEquals(cart.delivery(), "₹49");
        Assert.assertEquals(cart.total(), "₹248");
    }

    @Test(
        groups = { "regression" },
        description = "Orders of ₹999 or more get free delivery"
    )
    public void freeDeliveryAboveLimit() {
        CartPage cart = loginAsQaUser().addToCart(2).openCart();
        Assert.assertEquals(cart.delivery(), "Free");
        Assert.assertEquals(cart.total(), "₹3,999");
    }

    @Test(groups = { "regression" }, description = "Changing quantity updates the totals")
    public void changeQuantityUpdatesTotal() {
        CartPage cart = loginAsQaUser().addToCart(4).openCart();
        Assert.assertEquals(cart.total(), "₹348");
        cart.increaseQuantity(4).waitForTotal("₹647");
        Assert.assertEquals(cart.quantity(4), "2");
        Assert.assertEquals(cart.subtotal(), "₹598");
    }

    @Test(
        groups = { "regression" },
        description = "Removing the last item empties the cart"
    )
    public void removeItemEmptiesCart() {
        CartPage cart = loginAsQaUser().addToCart(3).openCart();
        cart.remove(3);
        Assert.assertTrue(cart.isEmpty(), "Empty cart message not shown");
        Assert.assertFalse(
            cart.isCheckoutEnabled(),
            "Checkout should be disabled for an empty cart"
        );
    }

    @Test(
        groups = { "regression" },
        description = "Quantity chosen on the details screen goes to the cart"
    )
    public void addFromDetailsWithQuantity() {
        ProductDetailsPage details = loginAsQaUser()
            .openProduct(5)
            .increaseQuantity(2)
            .addToCart();
        Assert.assertEquals(details.addedMessage(), "Added 3 to cart");
        ProductsPage products = details.goBack();
        Assert.assertEquals(products.cartBadge(), "3");
    }
}
