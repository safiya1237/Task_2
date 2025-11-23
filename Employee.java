package com.example.model;

public class Employee {
    private int id;
    private String name;
    private double salary;
    private String position;

    public Employee(int id, String name, double salary, String position) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.position = position;
    }

    public void work() {
        System.out.println(name + " is working…");
    }

    @Override
    public String toString() {
        return id + " | " + name + " | " + salary + " | " + position;
    }
}