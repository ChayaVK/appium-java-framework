package com.qamadeeasy.ch12;

// #region encap
public class Account {

    private String owner;          // hidden from other classes
    private double balance;        // hidden from other classes

    public Account(String owner, double openingBalance) {
        this.owner = owner;
        setBalance(openingBalance);
    }

    public double getBalance() {   // getter: read safely
        return balance;
    }

    public void setBalance(double balance) {   // setter: change safely
        if (balance < 0) {
            System.out.println("Rejected: balance cannot be negative");
            return;
        }
        this.balance = balance;
    }

    public String getOwner() {
        return owner;
    }
}
// #endregion
