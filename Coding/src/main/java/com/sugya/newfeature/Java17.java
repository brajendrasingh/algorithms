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
        Object obj = "Hello World";

        if (obj instanceof String s) {
            System.out.println(s.toLowerCase());
        }

        if (obj instanceof String s && s.length() > 5) {
            System.out.println(s);
        }
    }

    public void textBlock() {
        String json = """
                {
                    "name": "Raj",
                    "role": "Developer",
                    "skills": ["Java", "Spring Boot", "MSA", "AWS"]
                }
                """;

        System.out.println(json);
    }

    public void testRecord() {
        User user1 = new User(1, "Raj", "raj@example.com");
        User user2 = new User(1, "Arya Verma", "aryav@example.com");

        System.out.println(user1.name());

        // Auto-generated toString()
        System.out.println(user1);

        // Auto-generated equals() compares values, not references
        System.out.println(user1.equals(user2));
    }
}

record User(int id, String name, String email) {
    public User {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Email id is wrong");
        }
        email = email.trim().toLowerCase();
    }
}
