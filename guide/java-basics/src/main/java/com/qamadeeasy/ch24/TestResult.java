package com.qamadeeasy.ch24;

// #region model
public class TestResult {

    public enum Status { PASS, FAIL, SKIP }

    private final String name;
    private final Status status;
    private final double seconds;

    public TestResult(String name, Status status, double seconds) {
        this.name = name;
        this.status = status;
        this.seconds = seconds;
    }

    public String getName() { return name; }
    public Status getStatus() { return status; }
    public double getSeconds() { return seconds; }
}
// #endregion
