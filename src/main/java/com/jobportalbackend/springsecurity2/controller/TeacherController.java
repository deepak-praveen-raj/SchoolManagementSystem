package com.jobportalbackend.springsecurity2.controller;

import com.jobportalbackend.springsecurity2.model.Student;
import com.jobportalbackend.springsecurity2.service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("teacher")
public class TeacherController {


    @Autowired
    TeacherService teacherService;


    @GetMapping("getStudents")
    public List<Student> getStudents(){
        return teacherService.getStudents();
    }

    @PostMapping("getStudent")
    public ResponseEntity<Student> getStudent(@RequestParam(name = "name") String studentName){

        return teacherService.getStudentByName(studentName);


    }


    @PostMapping("addStudent")
    public ResponseEntity<String> addStudent(@RequestBody Student student){
        return teacherService.addStudent(student);
    }





}
