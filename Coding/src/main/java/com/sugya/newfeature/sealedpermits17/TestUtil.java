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

    public void processPayment() {
      //Payment payment = new UPI();
      //Payment payment = new Cash();
        Payment payment = new CreditCard();

        switch (payment) {
            case CreditCard cc -> cc.pay(1000);
            case UPI upi -> upi.pay(500);
            case Cash cash -> cash.pay(200);
        }
    }
}
