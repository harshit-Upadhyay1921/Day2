package com.example.day2part2.controller;

import com.example.day2part2.model.StudentModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Scanner;

@RestController
public class Home {
    @GetMapping("/")
    public StudentModel getStudent(){
        StudentModel student = new StudentModel(1,"Upadhyay","upadhyay@gmail.com");
        //StudentModel student2 = new StudentModel();
        return student;
    }

    @GetMapping("/print")
    public ArrayList<StudentModel> printStudent() {

        ArrayList<StudentModel> list = new ArrayList<>();

        list.add(new StudentModel(1, "Amit", "amit@gmail.com"));
        list.add(new StudentModel(2, "Rohit", "rohit@gmail.com"));
        list.add(new StudentModel(3, "Neha", "neha@gmail.com"));
        list.add(new StudentModel(4, "Priya", "priya@gmail.com"));
        list.add(new StudentModel(5, "Harshit", "harshit@gmail.com"));

        return list;
    }

}
