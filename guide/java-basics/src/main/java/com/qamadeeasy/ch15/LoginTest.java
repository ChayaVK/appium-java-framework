package com.qamadeeasy.ch15;

public class LoginTest extends BaseTest {
    @Override
    protected String testName() {
        return "LoginTest";
    }

    @Override
    protected void steps() {
        System.out.println("Type username, type password, tap Login");
    }
}
