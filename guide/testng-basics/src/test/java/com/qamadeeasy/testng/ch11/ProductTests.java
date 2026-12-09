package com.qamadeeasy.testng.ch11;

import com.qamadeeasy.testng.common.AppSession;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;

// #region products
public class ProductTests extends BaseTest {

    @Test(groups = {"smoke", "regression"})
    public void searchFindsWirelessProducts() {
        loginAsQaUser();
        type("search_input", "wireless");
        Assert.assertEquals(waitFor("product_count").getText(), "Showing 2 products");
        Assert.assertEquals(waitFor("product_name_1").getText(), "Wireless Earbuds");
        Assert.assertEquals(waitFor("product_name_10").getText(), "Wireless Mouse");
    }

    @Test(groups = "regression")
    public void searchWithNoMatchShowsMessage() {
        loginAsQaUser();
        type("search_input", "qwerty");
        Assert.assertEquals(waitFor("no_results").getText(), "No products found");
    }

    @Test(groups = "regression")
    public void sortPriceLowToHigh() {
        loginAsQaUser();
        tap("sort_button");                               // name -> price, low to high
        Assert.assertEquals(waitFor("sort_label").getText(),
                "Sorted by: Price (low to high)");
        List<Integer> prices = new ArrayList<>();
        for (WebElement price : driver().findElements(allPrices())) {
            prices.add(rupees(price.getText()));
        }
        List<Integer> sorted = new ArrayList<>(prices);
        sorted.sort(null);
        System.out.println("Prices on screen: " + prices);
        Assert.assertEquals(prices, sorted, "Prices should go up");
    }

    // every element whose ID starts with product_price_ (the attribute name differs)
    private static By allPrices() {
        return AppSession.platform().equals("ios")
                ? AppiumBy.iOSNsPredicateString("name BEGINSWITH 'product_price_'")
                : AppiumBy.xpath("//*[starts-with(@content-desc, 'product_price_')]");
    }
}
// #endregion
