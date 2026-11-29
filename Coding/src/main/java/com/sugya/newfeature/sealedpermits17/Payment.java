package com.sugya.newfeature.sealedpermits17;

/**
 * Every permitted direct subclass/implementation of a sealed type must choose one of these three modifiers
 * final, sealed or non-sealed
 */
public sealed interface Payment permits CreditCard, UPI, Cash {
    public void pay(double amount);
}
