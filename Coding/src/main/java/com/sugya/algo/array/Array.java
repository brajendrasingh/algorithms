package com.sugya.algo.array;

import java.util.Arrays;
import java.util.Random;


public class Array {

    public int sumOfArray(int[] a) {
        int sum = 0;

        for (int i : a)
            sum += i;

        return sum;
    }

    public int getLargest(int[] a) {
        int max = a[0];

        for (int i : a) {
            if (i > max)
                max = i;
        }

        return max;
    }

    public void getPair(int a[], int x) {

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a.length; j++) {
                if (a[i] + a[j] == x)
                    System.out.println(a[i] + "  " + a[j]);
            }
        }
    }

    public int getOddOccurrence(int a[]) {
        Arrays.sort(a);
        System.out.println(Arrays.toString(a));
        int res = 0;

        for (int i : a)
            res ^= i;

        return res;
    }

    public int maxOf(int a, int b) {
        return a > b ? a : b;
    }

    public int maxSubArraySum(int[] a) {

        int curr_max = a[0];
        int max_so_far = a[0];

        for (int i = 1; i < a.length; i++) {
            curr_max = maxOf(a[i], curr_max + a[i]);
            max_so_far = maxOf(curr_max, max_so_far);
        }

        return max_so_far;
    }

    public void reverseArray(int a[]) {

        int l = 0;
        int r = a.length - 1;
        int tmp;
        while (l < r) {
            tmp = a[l];
            a[l] = a[r];
            a[r] = tmp;
            l++;
            r--;
        }
    }

    public void testArray() {
        System.out.println("*********************************Arrays***********************************");
        Random r = new Random();
        int x = r.nextInt(30);
        int y = r.nextInt(10);

        int arr[] = new int[10];
        for (int i = 0; i < arr.length; i++)
            arr[i] = r.nextInt(50);

        com.sugya.algo.array.Array a = new com.sugya.algo.array.Array();
        /*
         * System.out.println(Arrays.toString(arr)+" Sum of array's elements  "+a
         * .sumOfArray(arr));
         * System.out.println("Greatest No. "+Arrays.toString(
         * arr)+" is  "+a.getLargest(arr)); //System.out.print("Pair is : ");
         * a.getPair(arr,50); System.out.println("Odd Occurrence is :"+
         * a.getOddOccurrence(new int[] { 2, 3, 5, 4, 5, 2, 4, 3, 5, 2,4, 4, 2
         * }));
         */
        System.out.println("==========>" + Arrays.toString(arr));
        a.reverseArray(arr);
        System.out.println("Reversed==>" + Arrays.toString(arr));
    }
}
