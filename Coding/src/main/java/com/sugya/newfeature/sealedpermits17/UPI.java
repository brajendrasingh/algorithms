package com.sugya.newfeature.sealedpermits17;

//sealed: Further inheritance allowed, but restricted to explicitly permitted types
public sealed class UPI implements Payment permits GooglePay, PhonePe {

    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using UPI");
    }
}

final class GooglePay extends UPI {
}

final class PhonePe extends UPI {
}