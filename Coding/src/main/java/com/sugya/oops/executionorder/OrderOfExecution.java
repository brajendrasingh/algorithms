package com.sugya.oops.executionorder;

public class OrderOfExecution {
    // 1. Static Block
    static {
        System.out.println("1. Static Block executed.");
    }

    // 2. Instance Block
    {
        System.out.println("2. Instance Block executed on new OrderOfExecution()");
    }

    // 3. Constructor
    OrderOfExecution() {
        System.out.println("3. Constructor executed on new OrderOfExecution()");
    }

    static void test() {
        System.out.println("4. Static method executed on demand.");
    }

    public static void main(String[] args) {
        System.out.println("--------------------------------");
//        test();
        OrderOfExecution obj1 = new OrderOfExecution();
//        test();
        System.out.println("--------------------------------");
    }
}