package com.sugya.algo.subarray;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SubArray {

    public void printSubArrays() {
        List<List<Integer>> list = new ArrayList<>();
        int[] arr = {1, 2, 3};
        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr.length; j++) {
                List<Integer> l = new ArrayList<>();
                for (int k = i; k <= j; k++) {
//                    System.out.print(arr[k] + " ");
                    l.add(arr[k]);
                }
//                System.out.println(l);
                list.add(l);
            }
        }
        System.out.println(list);
    }

    public int countSubarraysHavingSumK(int[] arr, int k) {
        // HashMap to store prefix sums frequencies
        Map<Integer, Integer> prefixSums = new HashMap<>();
        int res = 0;
        int currSum = 0;
        for (int i = 0; i < arr.length; i++) {
            currSum += arr[i];
            // If currSum is equal to desired sum then a new subarray is found.
            if (currSum == k)
                res++;
            // Check if the difference exists in the prefixSums map.
            if (prefixSums.containsKey(currSum - k))
                res += prefixSums.get(currSum - k);
            // Add currSum to the set of prefix sums.
            prefixSums.put(currSum, prefixSums.getOrDefault(currSum, 0) + 1);
        }
        System.out.println("SubArray Count:" + res);
        return res;
    }

    public int countSubArrays() {
        int[] arr = {1, 2, 3};
        int n = arr.length;
        return n * (n + 1) / 2;
    }
}
