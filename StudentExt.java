package com.example.model;

public class StudentExt extends Person {

    private String subject;

    public StudentExt(String name, int age, String subject) {
        super(name, age);      // calling parent constructor
        this.subject = subject;
    }

    public void study() {
        System.out.println(name + " is studying " + subject);
    }
}
