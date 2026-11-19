package com.sugya.oops.integerCatching;

public class IntegerCache {

    public static void main(String[] args) {
        inSide127To128();
        System.out.println("----------------------------------------------");
        outSide127To128();
        System.out.println("----------------------------------------------");
        valueOfVsNew();
    }

    static void inSide127To128() {
        Integer a = 100;
        Integer b = 100;

        System.out.println(a == b);
        System.out.println(a.equals(b));
    }

    static void outSide127To128() {
        Integer x = 200;
        Integer y = 200;

        System.out.println(x == y);
        System.out.println(x.equals(y));
    }

    //Integer.valueOf() uses the Integer cache.
    static void valueOfVsNew() {
        Integer a = Integer.valueOf(100);
        Integer b = Integer.valueOf(100);
        System.out.println(a == b);

//        Integer x = new Integer(100);
//        Integer y = new Integer(100);
//        System.out.println(x == y);
    }
}
