package com.qamadeeasy.tests;

import com.qamadeeasy.pages.ProductDetailsPage;
import com.qamadeeasy.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductTests extends BaseTest {

    @Test(groups = { "regression" }, description = "Search shows only matching products")
    public void searchFiltersProducts() {
        ProductsPage products = loginAsQaUser().search("watch");
        Assert.assertEquals(products.productCountText(), "Showing 1 product");
        Assert.assertEquals(products.productName(2), "Smart Watch");
    }

    @Test(groups = { "regression" }, description = "Search with no match shows a message")
    public void searchWithNoResults() {
        ProductsPage products = loginAsQaUser().search("laptop bag");
        Assert.assertEquals(products.productCountText(), "Showing 0 products");
        Assert.assertTrue(products.noResultsShown(), "'No products found' was not shown");
    }

    @Test(
        groups = { "regression" },
        description = "Sort by price puts the cheapest product first"
    )
    public void sortByPriceLowToHigh() {
        ProductsPage products = loginAsQaUser().tapSort();
        Assert.assertEquals(products.sortLabel(), "Sorted by: Price (low to high)");
        // USB-C Cable (₹199, id 6) must now appear above Phone Stand (₹299, id 4)
        Assert.assertEquals(products.productPrice(6), "₹199");
        Assert.assertTrue(
            products.priceY(6) < products.priceY(4),
            "Cheapest product is not first"
        );
    }

    @Test(
        groups = { "smoke", "regression" },
        description = "Product details show name, price and description"
    )
    public void productDetailsAreCorrect() {
        ProductDetailsPage details = loginAsQaUser().openProduct(2);
        Assert.assertEquals(details.name(), "Smart Watch");
        Assert.assertEquals(details.price(), "₹3,999");
        Assert.assertTrue(details.description().contains("heart rate"));
    }

    @Test(groups = { "regression" }, description = "Quantity stays between 1 and 5")
    public void quantityLimits() {
        ProductDetailsPage details = loginAsQaUser().openProduct(1);
        Assert.assertEquals(details.quantity(), "1");
        Assert.assertFalse(
            details.isMinusEnabled(),
            "Minus should be disabled at quantity 1"
        );
        details.increaseQuantity(4);
        Assert.assertEquals(details.quantity(), "5");
        Assert.assertFalse(
            details.isPlusEnabled(),
            "Plus should be disabled at quantity 5"
        );
    }
}
