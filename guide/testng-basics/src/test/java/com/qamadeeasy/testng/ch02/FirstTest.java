package com.qamadeeasy.testng.ch02;

import org.testng.Assert;
import org.testng.annotations.Test;

public class FirstTest {

    @Test
    public void additionWorks() {
        int total = 2 + 3;
        Assert.assertEquals(total, 5);
    }

    @Test
    public void countCheck() {
        String count = "Showing 10 products";
        Assert.assertTrue(count.contains("10"), "Count should mention 10");
    }

    @Test
    public void thisOneFails() {
        String cartCount = "2";
        Assert.assertEquals(cartCount, "3", "Cart badge after adding 3 items");
    }
}
