
package com.student.management;

public class Student {

    // Student variables
    public int id;
    public String name;
    public int age;
    public String course;

    // Constructor
    public Student(int id, String name, int age, String course) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
    }

    // Display student details
    public void display() {
        System.out.println("--------------------------------");
        System.out.println("Student ID     : " + id);
        System.out.println("Student Name   : " + name);
        System.out.println("Student Age    : " + age);
        System.out.println("Student Course : " + course);
        System.out.println("--------------------------------");
    }
}
