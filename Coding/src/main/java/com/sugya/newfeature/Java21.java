package com.sugya.newfeature;

public class Java21 {

    /**
     * Now passing null value will not throw NPE: use case null ->
     * Earlier only Supports primitives, String, & Enum but now supports switching on any Object
     */
    public void testSwitchPatternMatching() {
        Object obj = "";
        String response = switch (obj) {
            case null -> "Object is null";
            case Integer i -> "It is an integer: " + i;
            case String s when s.length() > 5 -> "Long string: " + s; // Guarded pattern
            case String s -> "Short string: " + s;
            default -> "Unknown type";
        };
        System.out.println("Java 21 Output: " + response);
    }

    /**
     *
     */
    public void testSequencedCollections() {

    }
}
