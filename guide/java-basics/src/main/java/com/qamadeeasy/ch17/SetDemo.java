package com.qamadeeasy.ch17;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class SetDemo {

    public static void main(String[] args) {
        // #region set
        List<String> categories = List.of("Audio", "Wearables", "Audio", "Accessories", "Wearables");

        Set<String> unique = new HashSet<>(categories);          // no order promised
        Set<String> inOrder = new LinkedHashSet<>(categories);   // keeps the order added
        Set<String> sorted = new TreeSet<>(categories);          // sorted A to Z

        System.out.println("HashSet size: " + unique.size());
        System.out.println("LinkedHashSet: " + inOrder);
        System.out.println("TreeSet: " + sorted);
        System.out.println("Had duplicates? " + (unique.size() < categories.size()));
        // #endregion

        // #region adddup
        Set<String> seen = new HashSet<>();
        System.out.println(seen.add("Audio"));     // true: added
        System.out.println(seen.add("Audio"));     // false: already there
        // #endregion
    }
}
