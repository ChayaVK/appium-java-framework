package com.qamadeeasy.ch11;

public class User {
    String username;
    String password;
    boolean locked;

    // #region constructors
    User(String username, String password) {
        this(username, password, false);   // call the other constructor
    }

    User(String username, String password, boolean locked) {
        this.username = username;
        this.password = password;
        this.locked = locked;
    }
    // #endregion

    // #region tostring
    @Override
    public String toString() {
        return "User{" + username + ", locked=" + locked + "}";
    }
    // #endregion
}
