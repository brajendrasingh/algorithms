package com.sugya.newfeature.sealedpermits17;

public class TestUtil {

    public void test() {
        Payment payment = new UPI();
        payment.pay(500);

        Payment creditCard = new CreditCard();
        creditCard.pay(1000);

        Payment cash = new Cash();
        cash.pay(200);
    }
}
