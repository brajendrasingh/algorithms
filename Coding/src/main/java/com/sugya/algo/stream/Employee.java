package com.sugya.algo.stream;

import java.util.List;

public class Employee {
    public int id;
    public String name;
    public int age;
    public double salary;
    public String city;
    public String dpt;
    public List<String> skills;

    public Employee() {
    }

    public Employee(String name, double salary, String city) {
        this.name = name;
        this.salary = salary;
        this.city = city;
    }

    public Employee(String name, int age, double salary, String city) {
        this.name = name;
        this.age = age;
        this.salary = salary;
        this.city = city;
    }

    public Employee(String name, double salary, String city, String dpt) {
        this.name = name;
        this.salary = salary;
        this.city = city;
        this.dpt = dpt;
    }

    public Employee(int id, String name, double salary, String city) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.city = city;
    }

    public Employee(String name, List<String> skills) {
        this.name = name;
        this.skills = skills;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getSalary() {
        return salary;
    }

    public String getCity() {
        return city;
    }

    public String getDpt() {
        return dpt;
    }

    public void setDpt(String dpt) {
        this.dpt = dpt;
    }

    public List<String> getSkills() {
        return skills;
    }

    public void setSkills(List<String> skills) {
        this.skills = skills;
    }

    @Override
    public String toString() {
        return "Employee{" + "Id=" + id + ", Name='" + name + '\'' + ", age=" + age + ", Salary=" + salary + ", City='" + city + '\'' + ", Department='" + dpt + '\'' + '}';
    }
}