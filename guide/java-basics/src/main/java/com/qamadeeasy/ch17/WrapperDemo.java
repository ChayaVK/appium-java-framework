package com.qamadeeasy.ch17;

import java.util.ArrayList;
import java.util.List;

public class WrapperDemo {

    public static void main(String[] args) {
        // #region wrappers
        List<Integer> counts = new ArrayList<>();   // List<int> is not allowed
        counts.add(5);                              // int 5 is boxed into an Integer
        int first = counts.get(0);                  // and unboxed back to int
        System.out.println(first + 1);
        System.out.println(Integer.MAX_VALUE);
        System.out.println(Integer.valueOf("15") + Double.valueOf("0.5"));
        // #endregion
    }
}
