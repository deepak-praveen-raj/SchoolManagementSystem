package com.jobportalbackend.springsecurity2.controller;

import com.jobportalbackend.springsecurity2.config.JwtConfig;
import com.jobportalbackend.springsecurity2.model.Student;
import com.jobportalbackend.springsecurity2.model.Teacher;
import com.jobportalbackend.springsecurity2.model.User;
import com.jobportalbackend.springsecurity2.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("admin")
public class AdminController {

    @Autowired
    AdminService adminService;

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    JwtConfig  jwtConfig;




    @PostMapping("addUser")
    public ResponseEntity<String> addUser(@RequestBody User user) {
//        System.out.println("step 1");

        adminService.addUser(user);

        return new ResponseEntity<>("New User Details Added", HttpStatus.OK);


    }

    @PostMapping("login")
    public String login(@RequestBody User user) {

        try{
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            user.getUsername(), user.getPassword()
                    )
            );

            return jwtConfig.generateToken(user.getUsername());
        }
        catch (Exception e){
            return e.getMessage();
        }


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
