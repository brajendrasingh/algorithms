package com.sugya.multithreading.platform;

public class Mythread {

    public void test() {
        Thread.startVirtualThread(() -> {
            System.out.println("Running on a virtual thread: " + Thread.currentThread());
        });
    }
}
