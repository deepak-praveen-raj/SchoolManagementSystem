package com.jobportalbackend.springsecurity2.controller;

import com.jobportalbackend.springsecurity2.model.Student;
import com.jobportalbackend.springsecurity2.model.Teacher;
import com.jobportalbackend.springsecurity2.model.User;
import com.jobportalbackend.springsecurity2.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("admin")
public class AdminController {

    @Autowired
    AdminService adminService;




    @PostMapping("addUser")
    public ResponseEntity<String> addUser(@RequestBody User user) {

        return adminService.addUser(user);

    }


    @PostMapping("addTeacher")
    public ResponseEntity<String> addTeacher(@RequestBody Teacher teacher){
        return adminService.addTeacher(teacher);
    }

    @GetMapping("getAllTeacher")
    public List<Teacher> getTeacherDetails(){

        return adminService.getAllTeacher();
    }

    @GetMapping("getAllStudent")
    public List<Student> getAllStudent(){
        return adminService.getAllStudents();
    }












}
