package com.sugya.newfeature;

public class Java17 {

    /**
     * Now returns a value directly
     * -> Replaces colon(:) & eliminates need for break stmt
     * Comma(,) separated labels
     */
    public void testSwitchExpression() {
        String[] days = {"", "MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY", "FRIDAY", "SATURDAY", "SUNDAY"};
        for (String day : days) {
            String response = switch (day) {
                case "MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY", "FRIDAY" -> "Weekday";
                //yield Returns value from multi-line code block
                case "SATURDAY", "SUNDAY" -> {
                    System.out.println("Time to relax!");
                    yield "Weekend"; // Used when a case requires a block of code
                }
                default -> "Invalid day";
            };
            System.out.println("Java 17 Output: " + response);
        }
    }

    public void testInstanceof() {

    }
}

