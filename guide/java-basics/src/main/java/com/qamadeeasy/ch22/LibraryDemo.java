package com.qamadeeasy.ch22;

import org.apache.commons.lang3.StringUtils;   // comes from the commons-lang3 library

public class LibraryDemo {

    public static void main(String[] args) {
        // #region lib
        System.out.println(StringUtils.capitalize("asha"));              // Asha
        System.out.println(StringUtils.isNumeric("1299"));               // true
        System.out.println(StringUtils.getDigits("Cart (3 items)"));     // 3
        System.out.println(StringUtils.abbreviate("Power Bank 10000 mAh", 15));
        // #endregion
    }
}
