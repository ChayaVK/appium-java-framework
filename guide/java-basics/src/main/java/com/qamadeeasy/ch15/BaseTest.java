package com.qamadeeasy.ch15;

// #region abstract
public abstract class BaseTest {

    // a normal method: same for every test
    public void run() {
        System.out.println("== Start " + testName() + " ==");
        steps();                              // each child fills this in
        System.out.println("== End " + testName() + " ==");
    }

    // abstract methods: no body here, the child MUST write them
    protected abstract String testName();

    protected abstract void steps();
}
// #endregion
