package com.sugya.algo.regex;

import java.util.Arrays;
import java.util.List;

public class RegexExample {
    public void test() {
        List<String> list1 = Arrays.asList("I  love  apple.", "Apple is good and apple has multivitamins", "Apple is rich in vitamin C");
        List<String> list = Arrays.asList("I  love  apple.");
        for (String s : list) {
            System.out.println("[" + s + "]");
            System.out.println((Arrays.stream(s.split(" ")).toList()));
            System.out.println((Arrays.stream(s.split("\\s+")).toList()));
            System.out.println("S=>" + (Arrays.stream(s.split("\\S+")).toList()));
            System.out.println((Arrays.stream(s.split("\\w+")).toList()));
            System.out.println("W=>" + (Arrays.stream(s.split("\\W+")).toList()));
        }
    }
}
