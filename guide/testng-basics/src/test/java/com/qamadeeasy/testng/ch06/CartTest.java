package com.qamadeeasy.testng.ch06;

import org.testng.annotations.Test;

public class CartTest {
    @Test public void addItem() { System.out.println("CartTest.addItem"); }
    @Test public void removeItem() { System.out.println("CartTest.removeItem"); }
    @Test public void deliveryFee() { System.out.println("CartTest.deliveryFee"); }
}
