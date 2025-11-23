package com.example.model;

public class EmployeeExt extends Person {

    private String department;

    public EmployeeExt(String name, int age, String department) {
        super(name, age);      // calling parent constructor
        this.department = department;
    }

    public void doWork() {
        System.out.println(name + " works in " + department);
    }
}
