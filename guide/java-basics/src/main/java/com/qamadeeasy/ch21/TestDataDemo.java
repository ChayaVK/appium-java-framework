package com.qamadeeasy.ch21;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.util.UUID;

public class TestDataDemo {

    public static void main(String[] args) {
        // #region random
        Random random = new Random();
        int qty = random.nextInt(5) + 1;                 // 1 to 5
        String username = "user" + System.currentTimeMillis();
        String id = UUID.randomUUID().toString().substring(0, 8);
        String stamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("HHmmss"));

        System.out.println("Quantity: " + qty);
        System.out.println("Username: " + username);
        System.out.println("Order note id: " + id);
        System.out.println("Name: Asha_" + stamp);
        // #endregion
    }
}
