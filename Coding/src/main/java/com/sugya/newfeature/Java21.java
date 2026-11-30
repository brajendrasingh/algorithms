package com.sugya.newfeature;

import java.util.ArrayList;
import java.util.List;
import java.util.SequencedCollection;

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
        SequencedCollection<String> fruits = new ArrayList<>(List.of("Banana", "Cherry"));

        // Add elements at both ends
        fruits.addFirst("Apple");   // [Apple, Banana, Cherry]
        fruits.addLast("Date");     // [Apple, Banana, Cherry, Date]

        // Retrieve first and last elements
        System.out.println("First: " + fruits.getFirst()); // Apple
        System.out.println("Last: " + fruits.getLast());   // Date

        // Get a reversed view (not a copy; changes reflect in the original)
        SequencedCollection<String> reversed = fruits.reversed();
        System.out.println("Reversed: " + reversed); // [Date, Cherry, Banana, Apple]

        // Remove elements from both ends
        fruits.removeFirst(); // Removes "Apple"
        fruits.removeLast();  // Removes "Date"
        System.out.println("Remaining: " + fruits); // [Banana, Cherry]
    }

    public void testRecordPattern() {
        Object obj = new Point(4, 5);
        if (obj instanceof Point(int x, int y)) {
            System.out.println(x + y);
        }
    }
}

record Point(int x, int y) {
}
