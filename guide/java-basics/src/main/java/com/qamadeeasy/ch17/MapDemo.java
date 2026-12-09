package com.qamadeeasy.ch17;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class MapDemo {

    public static void main(String[] args) {
        // #region create
        Map<String, String> users = new LinkedHashMap<>();
        users.put("qauser", "Pass@123");
        users.put("lockeduser", "Pass@123");
        users.put("guest", "Guest@123");

        System.out.println(users.get("guest"));                     // Guest@123
        System.out.println(users.containsKey("slowuser"));
        System.out.println(users.getOrDefault("nobody", "no such user"));
        users.put("guest", "NewPass@1");                            // same key: replaced
        System.out.println(users.size() + " users");
        // #endregion

        // #region loop
        for (Map.Entry<String, String> e : users.entrySet()) {
            System.out.println(e.getKey() + " -> " + e.getValue());
        }
        System.out.println(users.keySet());
        System.out.println(users.values());
        // #endregion

        // #region count
        String[] results = {"PASS", "FAIL", "PASS", "SKIP", "PASS", "FAIL"};
        Map<String, Integer> counts = new TreeMap<>();
        for (String r : results) {
            counts.put(r, counts.getOrDefault(r, 0) + 1);
        }
        System.out.println(counts);
        // #endregion

        // #region types
        Map<String, Integer> hash = new HashMap<>();
        hash.put("timeout", 10);
        hash.put("retries", 2);
        System.out.println("timeout = " + hash.get("timeout"));
        // #endregion
    }
}
