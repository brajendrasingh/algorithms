package com.sugya;

import com.sugya.algo.org.Wip;
import com.sugya.algo.org.SPG;
import com.sugya.algo.stream.JavaNumericStream;
import com.sugya.algo.stream.JavaObjectStream;
import com.sugya.multithreading.virtual.MyVertualThread;
public class Main {

    public static void main(String[] args) {
        System.out.println("---------------------------------------------------");
//        new SubArray().printSubArrays();
//        new SPG().longestSubArrayWhoseSumIsX(new int[]{1,2,3,4,5,6}, 15);
//        new SubArray().countSubarraysHavingSumK(new int[]{1,2,3,4,5,6}, 5);
//        new JavaObjectStream().sortByNumericValue();
//        new JavaNumericStream().splitEvenOdd();
//        new JavaObjectStream().groupEmployeesByAgeRange();
//        new JavaObjectStream().groupingByDepartment();
//        new MyVertualThread().threadBuilderApproach();
//        System.out.println("--------------");
//        new MyVertualThread().bulkExecution();
//        new Dttl().countWordOccurrences();
//        new RegexExample().test();
        new Wip().groupByDateAndSum();
        System.out.println("---------------------------------------------------");
    }
}
