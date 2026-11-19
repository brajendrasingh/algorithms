package com.sugya.algo.manipulation;

import java.util.Arrays;
import java.util.Stack;

public class Manipulation {

    public void anagramsString() {
        String[] s = {"ABC", "BCA", "ACB", "BAC", "hksj"};
        int counter = 0;
        for (int i = 0; i < s.length; i++) {
            char[] a = s[i].toCharArray();
            System.out.print(new String(a));
            Arrays.sort(a);
            for (int j = i + 1; j < s.length; j++) {
                char[] b = s[j].toCharArray();
                System.out.println("      => " + new String(b));
                Arrays.sort(b);
                if (Arrays.equals(a, b)) {
                    counter++;
                }
            }
        }
        System.out.println("\nCounter: " + counter);
    }

    public void manipulateString() {
        String[] s = {"ABC", "BCA", "ACB", "BAC", "hksj"};
        int counter = 0;
        for (int i = 0; i < s.length; i++) {
            String a = s[i];
//            Collections.sort(a);
            for (int j = 0; j < s.length; j++) {
                String b = s[j];
//                Collections.sort(b);
                if (a.equals(b)) {
                    counter++;
                    System.out.println(s[j]);
                }
            }
        }
    }

    public void isValidParenthesis() {
        String[] strArr = {"", "{[()]}", ")))", "()()", "(((", "[(()())]", "[[[{}]]]"};
        for (String str : strArr) {
            char[] a = str.toCharArray();
            Stack<Character> st = new Stack<>();
            for (int i = 0; i < str.length(); i++) {
                if (a[i] == '{' || a[i] == '[' || a[i] == '(') {
                    st.push(a[i]);
                } else {
                    if (st.isEmpty()) {
                        System.out.println(str + ": Invalid");
                        return;
                    }
                    char c = st.pop();
                    if (a[i] == ')' && c != '(' || a[i] == '}' && c != '{' || a[i] == ']' && c != '[') {
                        System.out.println(str + ": Invalid");
                    }
                }
            }
            if (st.size() == 0)
                System.out.println(str + ": Valid");
            else
                System.out.println(str + ": Invalid");
        }
    }
}
