package com.sugya.multithreading.virtual;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.stream.Collectors;

public class MyVertualThread {

    public void test() {
        String str = "AABBCDEF";
//        Map<Character, Long> m = str.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(c -> c, Collectors.counting()));
//        System.out.println(m);


        Map<Character, Integer> mm = new HashMap<>();
        for (char c : str.toCharArray()) {
            mm.put(c, mm.getOrDefault(c, 0) + 1);
        }

        for (Map.Entry<Character, Integer> e : mm.entrySet()) {
            System.out.println(e.getKey() + " - " + e.getValue());
        }
    }

    public void threadBuilderApproach1() {
        try {
            Thread.Builder builder = Thread.ofVirtual().name("Virtual Thread");
            Runnable task = () -> {
                System.out.println("Running thread");
            };
            Thread t = builder.start(task);
            System.out.println("Thread t name: " + t.getName());
            // Sleep for 1 second
            Thread.sleep(1000);
            t.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void threadApproach() {
        Runnable task = () -> System.out.println("Running via startVirtualThread");
        // Creates and instantly starts the virtual thread
        Thread thread = Thread.startVirtualThread(task);
    }

    public void fluentBuilderApiApproach() {
        Thread thread = Thread.ofVirtual().name("io-worker-", 1).start(() -> {
            System.out.println("Running via ofVirtual().start()");
        });
    }

    public void bulkExecution() {
        List<Future<String>> futures = new ArrayList<>();
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            futures.add(executor.submit(() -> {
                // Simulating blocking API call
                Thread.sleep(100);
                return "Result from API 1 using future";
            }));
            executor.submit(() -> {
                // Perform blocking database/API calls here
                return "Result";
            });
            executor.submit(() -> System.out.println("Task 1 running in a virtual thread"));
            executor.submit(() -> System.out.println("Task 2 running in a virtual thread"));
        } // Executor automatically closes, waiting for tasks to finish

        try {
            for (Future<String> future : futures) {
                System.out.println(future.get()); // .get() retrieves the return value
            }
        } catch (Exception e) {
        }
    }
}
