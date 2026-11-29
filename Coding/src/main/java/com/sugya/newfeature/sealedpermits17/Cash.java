package com.sugya.newfeature.sealedpermits17;

/**
 * non-sealed: Opens the hierarchy; anyone can extend/implement that type
 * Now any class can extend OtherPayment
 **/
public non-sealed class Cash implements Payment {

    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using Cash");
    }
}
