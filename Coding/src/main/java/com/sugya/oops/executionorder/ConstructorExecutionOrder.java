package com.sugya.oops.executionorder;

public class ConstructorExecutionOrder {
    public static void main(String[] args) {
        ConstructorExecutionOrder outer = new ConstructorExecutionOrder();
        Puppy puppy = outer.new Puppy();
    }

    class Animal {
        Animal() {
            System.out.println("Grandparent: Animal constructor");
        }
    }

    class Dog extends Animal {
        Dog() {
            System.out.println("Parent: Dog constructor");
        }
    }

    class Puppy extends Dog {
        Puppy() {
            System.out.println("Child: Puppy constructor");
        }
    }
}