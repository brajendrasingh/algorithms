package com.sugya.newfeature.sealedpermits17;

//final: No further inheritance allowed
public final class CreditCard implements Payment {

    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using Credit Card");
    }
}
