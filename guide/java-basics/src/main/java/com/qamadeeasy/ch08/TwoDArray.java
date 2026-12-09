package com.qamadeeasy.ch08;

public class TwoDArray {

    public static void main(String[] args) {
        // #region table
        String[][] loginData = {
                {"qauser",     "Pass@123", "success"},
                {"lockeduser", "Pass@123", "locked"},
                {"wronguser",  "nope",     "error"}
        };
        System.out.println("Rows: " + loginData.length);
        System.out.println("Columns: " + loginData[0].length);
        System.out.println("Row 2, column 1: " + loginData[1][0]);

        for (String[] row : loginData) {
            System.out.println(row[0] + " -> expect " + row[2]);
        }
        // #endregion
    }
}
