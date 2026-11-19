package com.sugya.oops.executionorder;

public class TryCatchFinallyOrder {

    public static void testExecution(boolean causeError) {
        try {
            System.out.println("1. Inside TRY block");
            if (causeError) {
                int result = 10 / 0; // Throws ArithmeticException
            }
            System.out.println("2. Ending TRY block (No error)");
        } catch (ArithmeticException e) {
            System.out.println("3. Inside CATCH block (Error handled)");
            //throw new RuntimeException();
        } finally {
            System.out.println("4. Inside FINALLY block (Always runs)");
        }
        System.out.println("5. Outside the structure entirely\n");
    }

    public static void main(String[] args) {
        System.out.println("--- RUN 1: No Error ---");
        testExecution(false);

        System.out.println("--- RUN 2: With Error ---");
        testExecution(true);
    }
}
