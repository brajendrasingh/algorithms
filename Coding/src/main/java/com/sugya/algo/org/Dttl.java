package com.sugya.algo.org;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Dttl {

    public void countWordOccurrences() {
        String word = "apple";
        List<String> list = Arrays.asList("I love apple.",
                "Apple is good and apple has multivitamins",
                "Apple is rich in vitamin C");

        List<Long> l = list.stream().map(d -> Arrays.stream(d.split(" ")).filter(s -> s.equalsIgnoreCase("apple")).count()).collect(Collectors.toList());
        l.forEach(i -> System.out.print(i + ", "));
        System.out.println();
        for (String s : list) {
            System.out.print(Arrays.stream(s.split(" ")).filter(st -> st.equalsIgnoreCase("apple")).count() + ", ");
        }
        System.out.println();

        List<Long> counts = new ArrayList<>();

        list.forEach(s -> counts.add(Arrays.stream(s.split("\\W+")).filter(w -> w.equalsIgnoreCase("apple")).count()));
        System.out.println(counts);
    }
}
