package com.sugya.algo.stream;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class JavaNumericStream {

    public static void splitEvenOdd() {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 0, 10);
        Map<Boolean, List<Integer>> map = numbers.stream().collect(Collectors.partitioningBy(n -> n % 2 == 0));

        List<List<Integer>> l = Arrays.asList(map.get(true), map.get(false));
        System.out.println("Splitted: " + l);
        System.out.println("===============================");
        Map<Boolean, Long> m = numbers.stream().collect(Collectors.partitioningBy(num -> (num % 2 == 0), Collectors.counting()));
        System.out.println(m);
    }

    public static void printNumbersOnly() {
        char[] ch = {'a', 'v', '1', '4'};
        //new String(ch).chars().filter(Character::isDigit).mapToObj(c -> (char) c).forEach(System.out::println);
        new String(ch).chars().filter(c -> c >= '0' && c <= '9').mapToObj(c -> (char) c).forEach(System.out::println);
    }

    public static void print2ndHighest() {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
        System.out.println(list.stream().sorted((a, b) -> b - a).skip(1).findFirst().get());
    }

    public void evenNumber() {
        //.filter(n -> n%2 == 0)
    }

    // very tricky after reversed(): comparingInt((Integer e)->e)
    public void reverseSort() {
        List<Integer> list = Arrays.asList(10, 15, 8, 49, 25, 98, 98, 32, 15);
//        list.stream().sorted(Comparator.comparingInt((Integer e)->e).reversed()).forEach(System.out::println);
        list.stream().sorted((i1, i2) -> i2 - i1).forEach(System.out::println);
    }

    public void maxElement() {
        List<Integer> list = Arrays.asList(10, 15, 8, 49, 25, 98, 98, 32, 15);
        int max = list.stream().max(Integer::compare).get();
        System.out.println(max);

        System.out.println(Arrays.stream(new int[]{1, 2, 3, 2, 4, 5, 3, 6, 2}).max().getAsInt());
    }

    public void numberStartingWithOne() {
        List<Integer> myList = Arrays.asList(10, 15, 8, 49, 25, 98, 32);
        myList.stream().map(s -> s + "").filter(s -> s.startsWith("1")).forEach(System.out::println);
        //For counting element
        long count = myList.stream().count();
    }

    public void printSequence() {
        IntStream.rangeClosed(0, 9).forEach(System.out::println);
    }

    public void numericSort() {
        IntStream.of(5, 3, 8, 1).sorted().forEach(System.out::print);
        System.out.println("\n--------------");
        IntStream.of(5, 3, 8, 1).boxed().sorted(Comparator.reverseOrder()).forEach(System.out::print);
        System.out.println("");
    }

    //anyMatch(predicate), findFirst()=sequential stream, findAny()=parallel stream
    public void searchNumber() {
        List<Integer> numbers = Arrays.asList(5, 3, 8, 1, 9);
        int target = 8;
        boolean found = numbers.stream().anyMatch(n -> n == target);
        System.out.println("anyMatch():: Does " + target + " exist? " + found);

        Optional<Integer> result = numbers.stream().filter(n -> n == target).findFirst();
        result.ifPresent(n -> System.out.println("findFirst()::Found: " + n));
    }

    public void duplicates() {
        // 1st approach: by set
        int[] numbers = {1, 2, 3, 2, 4, 5, 3, 6, 2};
        Set<Integer> seen = new HashSet<>();
        int[] duplicates = Arrays.stream(numbers).filter(num -> !seen.add(num)).distinct().toArray();
        System.out.println("Duplicate numbers: " + Arrays.toString(duplicates));// Output: [2, 3]

        // 2nd approach: groupingBy
        int[] duplicate = Arrays.stream(numbers).boxed().collect(Collectors.groupingBy(num -> num, Collectors.counting()))
                .entrySet().stream().filter(entry -> entry.getValue() > 1).mapToInt(Map.Entry::getKey).toArray();
    }

    public void updateArray() {
        List<Integer> numbers = List.of(0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        numbers.stream().map(n -> n * 2).forEach(System.out::println);
    }

    public void frequencyCount() {
        List<Integer> numbers = List.of(1, 2, 3, 2, 4, 5, 3, 6, 2);
        Map<Integer, Long> frequencyMap = numbers.stream().collect(Collectors.groupingBy(n -> n, Collectors.counting()));
        System.out.println(frequencyMap);
    }

}
