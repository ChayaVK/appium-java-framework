package com.qamadeeasy.ch11;

public class UserDemo {

    public static void main(String[] args) {
        User qaUser = new User("qauser", "Pass@123");
        User locked = new User("lockeduser", "Pass@123", true);
        System.out.println(qaUser);     // uses toString()
        System.out.println(locked);
    }
}
