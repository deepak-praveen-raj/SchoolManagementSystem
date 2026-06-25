package com.jobportalbackend.springsecurity2.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("admin")
public class AdminController {


    @GetMapping("getAllTeacher")
    public String getTeacherDetails(){

        return "All Teacher Details";
    }

    @GetMapping
    public String getAllStudent(){
        return "All Student Details";
    }


}
