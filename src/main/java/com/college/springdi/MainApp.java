package com.college.springdi;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp {

    public static void main(String[] args) {

        ApplicationContext context =
                new ClassPathXmlApplicationContext("applicationContext.xml");

        // Constructor Injection Example
        Student student1 = (Student) context.getBean("studentConstructor");
        System.out.println("Constructor Injection:");
        student1.displayInfo();

        System.out.println();

        // Setter Injection Example
        Student student2 = (Student) context.getBean("studentSetter");
        System.out.println("Setter Injection:");
        student2.displayInfo();
    }
}