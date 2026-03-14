package com.college.springdi;

public class Student {

    private String name;
    private Course course;

    public Student() {}

    // Constructor Injection
    public Student(String name, Course course) {
        this.name = name;
        this.course = course;
    }

    // Setter Injection
    public void setName(String name) {
        this.name = name;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public void displayInfo() {
        System.out.println("Student Name: " + name);
        System.out.println("Course: " + course.getCourseName());
    }
}