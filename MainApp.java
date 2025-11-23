package com.example.app;

import com.example.model.*;

public class MainApp {
    public static void main(String[] args) {

        // Inheritance Demo
        System.out.println("=== Inheritance ===");
        StudentExt s = new StudentExt("Juveriya", 17, "Biology");
        EmployeeExt e = new EmployeeExt("Amina", 25, "HR");
        s.introduce();
        s.study();
        e.introduce();
        e.doWork();

        // Polymorphism Demo
        System.out.println("\n=== Polymorphism ===");
        Worker w1 = new StudentWorker();
        Worker w2 = new EmployeeWorker();
        Worker w3 = new Worker();
        w1.work();
        w2.work();
        w3.work();

        // Abstraction Demo
        System.out.println("\n=== Abstraction (Printable) ===");
        Printable p = new PrintableStudent("Sara", 18, "Math");
        p.printData();
    }
}
