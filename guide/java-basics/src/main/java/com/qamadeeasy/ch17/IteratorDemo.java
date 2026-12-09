package com.qamadeeasy.ch17;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class IteratorDemo {

    public static void main(String[] args) {
        // #region iterator
        List<String> results = new ArrayList<>(List.of("PASS", "FAIL", "PASS", "FAIL"));
        Iterator<String> it = results.iterator();
        while (it.hasNext()) {
            if (it.next().equals("FAIL")) {
                it.remove();                 // safe way to remove while looping
            }
        }
        System.out.println(results);
        // #endregion
    }
}
