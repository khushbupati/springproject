package com.jsp.sec1;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {

    private Course course;

    // Constructor Injection (BEST PRACTICE)
    @Autowired
    public Student(Course course) {
        this.course = course;
    }

    public void study() {
        course.display();
    }
}
