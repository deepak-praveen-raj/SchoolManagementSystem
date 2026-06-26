package com.jobportalbackend.springsecurity2.controller;

import com.jobportalbackend.springsecurity2.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("student")
public class StudentController {

    @Autowired
    StudentService studentService;

    @GetMapping("getAttendance/{student}")
    public int getAttendance(@PathVariable String student){
        return studentService.getAttendance(student);

    }


}
