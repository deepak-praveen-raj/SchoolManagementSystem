package com.jobportalbackend.springsecurity2.controller;

import com.jobportalbackend.springsecurity2.config.JwtConfig;
import com.jobportalbackend.springsecurity2.model.User;
import com.jobportalbackend.springsecurity2.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("student")
public class StudentController {

    @Autowired
    StudentService studentService;

    @Autowired
    AuthenticationManager authManager;

    @Autowired
    JwtConfig jwtConfig;

    @GetMapping("getAttendance/{student}")
    public int getAttendance(@PathVariable String student){
        return studentService.getAttendance(student);

    }

    @PostMapping("login")
    public String login(@RequestBody User user) {

        Authentication authentication =
                authManager.authenticate(
                        new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword())
                );

        return jwtConfig.generateToken(user.getUsername());


    }


}
