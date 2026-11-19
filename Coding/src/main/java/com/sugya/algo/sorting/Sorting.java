package com.sugya.algo.sorting;

import java.util.*;

public class Sorting {
    public void sortNumericArray() {
        int[] numbers = {6,5, 8,4, 2, 9, 1, 3,7};
        //Integer[] numbers = {6, 5, 8, 4, 2, 9, 1, 3, 7};
        Arrays.sort(numbers);
//      Arrays.sort(numbers, Collections.reverseOrder());
        //System.out.println(Arrays.toString(numbers));

        List<Integer> list = new ArrayList<>(List.of(6, 5, 8, 4, 2, 9, 1, 3, 7));
//      Collections.sort(list, Collections.reverseOrder()); //old way
      list.sort(Comparator.reverseOrder());
//        list.sort((x, y) -> y - x);
        System.out.println(list);
    }

    public void sortCharArray() {
        char[] characters = {'a', 'b', 'c', 'd', 'i', 'h', 'e', 'f', 'g'};
//      Arrays.sort(characters, Collections.reverseOrder());
        Arrays.sort(characters);
        System.out.println(Arrays.toString(characters));


        //Character[] result = "str".chars().mapToObj(c -> (char) c).sorted().toArray(Character[]::new);

        List<Character> list = new ArrayList<>(List.of('a', 'b', 'c', 'd', 'i', 'h', 'e', 'f', 'g'));
//      Collections.sort(list, Collections.reverseOrder()); //old way
        list.sort(Comparator.reverseOrder());
        System.out.println(list);
    }

    public void sortStringArray() {
        String[] strArray = {"AA", "BB", "ZZ", "GG", "HH", "II", "CC", "DD", "EE", "FF"};
        Arrays.sort(strArray, Collections.reverseOrder());
        System.out.println(Arrays.toString(strArray));

        List<String> list = new ArrayList<>(List.of("AA", "BB", "ZZ", "GG", "HH", "II", "CC", "DD", "EE", "FF"));
        Collections.sort(list, Collections.reverseOrder()); //old way
//      list.sort(Comparator.reverseOrder());
        System.out.println(list);
    }
}
