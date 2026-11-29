package com.sugya.algo.thread;

public class ThreadCallingUtil {
    public static void thread() {
        com.sugya.algo.thread.Threads th = new com.sugya.algo.thread.Threads();
        Thread t = new Thread(th);
        t.start();
        System.out.println("===============");
        t.run();
    }
}
