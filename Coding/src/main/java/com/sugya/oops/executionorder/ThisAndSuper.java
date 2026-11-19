package com.sugya.oops.executionorder;

//this & super
public class ThisAndSuper {
    String name;
    public static void main(String[] args) {
        System.out.println("--------------------------------");
//        new Animal();
        //this.testStatic();//Compilation error
        System.out.println("--------------------------------");
    }

    public static void testStatic() {
        //this.name;//Compilation error
        System.out.println("this can't be used in a static method?: Compilation error\n");
    }
}

class Animal {
    String species;

    //this can't be used in a static method?: Compilation error
    //It must be the first statement in the constructor. but in jdk-25 it works: Compilation error
    //You cannot use this() and super() together in the same constructor.
    public Animal() {
        this("species");
        System.out.println("Inside Animal default constructor \n");
    }

    public Animal(String species) {
        this.species = species;
        System.out.println("Animal (Parent) constructor set species to: " + species);
    }
}

class Dog extends Animal {
    String breed;

    Dog() {
        //this("breed", "species");
        super();// Compilation error
        System.out.println("Dog (Child) constructor");
    }

    public Dog(String breed, String species) {
        super(); //this() in one constructor and super() in another constructor is allowed
        this.breed = breed;
        System.out.println("Dog (Child) constructor set breed to: " + breed);
    }
}