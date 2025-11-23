package com.example.model;

public class PrintableStudent implements Printable {
    private String name;
    private int age;
    private String subject;

    public PrintableStudent(String name, int age, String subject) {
        this.name = name;
        this.age = age;
        this.subject = subject;
    }

    @Override
    public void printData() {
        System.out.println("Name: " + name + ", Age: " + age + ", Subject: " + subject);
    }
}
