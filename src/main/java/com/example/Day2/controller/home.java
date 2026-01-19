package com.example.Day2.controller;

import com.example.Day2.model.StudentModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class home {

    @GetMapping("/")
    public List<StudentModel> getStudents() {

        List<StudentModel> students = new ArrayList<>();

        students.add(new StudentModel(1, "Aayush", "aayush@gmail.com"));
        students.add(new StudentModel(2, "Abhinav", "abhinav@gmail.com"));
        students.add(new StudentModel(3, "Aditya", "aditya@gmail.com"));
        students.add(new StudentModel(4, "Vikas", "vikas@gmail.com"));
        students.add(new StudentModel(5, "kunal", "kunal@gmail.com"));

        return students;
    }
}