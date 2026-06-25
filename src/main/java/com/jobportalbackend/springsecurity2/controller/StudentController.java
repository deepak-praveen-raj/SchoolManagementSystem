package com.jobportalbackend.springsecurity2.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("student")
public class StudentController {

    @GetMapping("getAttendance/{student}")
    public String getAttendance(@PathVariable String student){
        return "getAttendance";

    }


}
