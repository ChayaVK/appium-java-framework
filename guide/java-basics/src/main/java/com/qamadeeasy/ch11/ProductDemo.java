package com.qamadeeasy.ch11;

public class ProductDemo {

    public static void main(String[] args) {
        // #region objects
        Product earbuds = new Product("Wireless Earbuds", 1499, 25);
        Product webcam = new Product("Webcam HD", 2199, 0);

        earbuds.printDetails();
        webcam.printDetails();
        System.out.println("Earbuds in stock? " + earbuds.isInStock());
        System.out.println("Webcam in stock? " + webcam.isInStock());

        earbuds.price = 1299;       // change one object only
        earbuds.printDetails();
        webcam.printDetails();      // webcam is not affected
        // #endregion
    }
}
