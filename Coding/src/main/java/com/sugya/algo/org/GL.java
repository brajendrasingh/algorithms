package com.sugya.algo.org;

import java.util.ArrayList;
import java.util.List;

public class GL {

    public void weightedStrings() {
        System.out.println("Weight: 1  => " + smallestString(1));
        System.out.println("Weight: 3  => " + smallestString(3));
        System.out.println("Weight: 12 => " + smallestString(12));
        System.out.println("Weight: 25 => " + smallestString(25));
        System.out.println("Weight: 60 => " + smallestString(60));
    }

    public static String smallestString(long weight) {
        List<Long> weights = new ArrayList<>();
        weights.add(1L); // Weight of 'A'

        // Precompute weights up to 'Z' (26 letters) or until exceeding target weight
        for (int i = 2; i <= 26; i++) {
            long prevWeight = weights.get(weights.size() - 1);
            // Overflow-safe check: equivalent to (i + 1) * prevWeight > weight
            if (weight / (i + 1) < prevWeight) {
                break;
            }
            weights.add((i + 1) * prevWeight);
        }

        StringBuilder result = new StringBuilder();
        // Greedily pick from the largest valid character down to 'A'
        for (int i = weights.size() - 1; i >= 0; i--) {
            long currentWeight = weights.get(i);
            long count = weight / currentWeight;
            if (count > 0) {
                char ch = (char) ('A' + i);
                for (int c = 0; c < count; c++) {
                    result.append(ch);
                }
                weight %= currentWeight;
            }
        }
        // Reverse to ensure the string is alphabetically smallest
        return result.reverse().toString();
    }
}

