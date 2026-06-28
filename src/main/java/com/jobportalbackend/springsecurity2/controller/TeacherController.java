package com.jobportalbackend.springsecurity2.controller;

import com.jobportalbackend.springsecurity2.config.JwtConfig;
import com.jobportalbackend.springsecurity2.model.Student;
import com.jobportalbackend.springsecurity2.model.User;
import com.jobportalbackend.springsecurity2.service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("teacher")
public class TeacherController {


    @Autowired
    TeacherService teacherService;

    @Autowired
    AuthenticationManager authManager;

    @Autowired
    JwtConfig jwtConfig;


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

    @PostMapping("login")
    public String login(@RequestBody User user) {

        Authentication authentication =
                authManager.authenticate(
                        new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword())
                );

        return jwtConfig.generateToken(user.getUsername());


    }






}
