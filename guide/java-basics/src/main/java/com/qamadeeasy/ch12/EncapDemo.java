package com.qamadeeasy.ch12;

public class EncapDemo {

    public static void main(String[] args) {
        // #region use
        BankAccountBad bad = new BankAccountBad();
        bad.balance = -5000;                       // nothing stops this!
        System.out.println("Bad balance: " + bad.balance);

        Account good = new Account("Asha", 1000);
        good.setBalance(-5000);                    // the setter refuses
        System.out.println(good.getOwner() + " has " + good.getBalance());
        // good.balance = -5000;                   // compile error: balance is private
        // #endregion
    }
}
