package com.example.model;

public class Student extends Person implements Printable {

    private int rollNumber;

    public Student(String name, int age, int rollNumber) {
        super(name, age);
        this.rollNumber = rollNumber;
    }

    @Override
    public void printData() {
        System.out.println("Name: " + name + ", Age: " + age + ", Roll: " + rollNumber);
    }
}
