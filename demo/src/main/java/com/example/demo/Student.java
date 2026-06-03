package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {
    Pen p;

    @Autowired
    public void setPen(Pen p){
        this.p = p;
    }

    Writer w;

    public void study(){
        System.out.println("I am studying");
    }

    public Student(){
        System.out.println("Student object has been created");
    }

    public void writeExam(){
        w.write();
    }
}
