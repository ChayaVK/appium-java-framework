package com.qamadeeasy.ch09;

public class BuilderDemo {

    public static void main(String[] args) {
        // #region builder
        StringBuilder report = new StringBuilder();
        report.append("Test report\n");
        for (int i = 1; i <= 3; i++) {
            report.append("Test ").append(i).append(": PASS\n");
        }
        report.append("All done");
        System.out.println(report.toString());

        StringBuilder word = new StringBuilder("level");
        System.out.println(word.reverse());   // reverse a text
        // #endregion
    }
}
