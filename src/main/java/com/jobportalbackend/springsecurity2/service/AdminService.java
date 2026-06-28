package com.jobportalbackend.springsecurity2.service;


import com.jobportalbackend.springsecurity2.model.Student;
import com.jobportalbackend.springsecurity2.model.Teacher;
import com.jobportalbackend.springsecurity2.model.User;
import com.jobportalbackend.springsecurity2.repository.AdminRepository;
import com.jobportalbackend.springsecurity2.repository.StudentRepository;
import com.jobportalbackend.springsecurity2.repository.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {


    @Autowired
    private TeacherRepository teacherRepository;

    @Autowired
    private StudentRepository studentRepository;


    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Autowired
    AdminRepository adminRepository;



    public ResponseEntity<String> addTeacher(Teacher teacher) {

        teacherRepository.save(teacher);

        return new ResponseEntity<>("New Teacher Details Added",HttpStatus.OK);



    }

    public List<Teacher> getAllTeacher() {

        return teacherRepository.findAll();
    }

    public List<Student> getAllStudents() {
        return studentRepository. findAll();

    }

    public ResponseEntity<String> addUser(User user) {

        user.setPassword(passwordEncoder.encode(user.getPassword()));


        adminRepository.save(user);

        return  new ResponseEntity<>("New User Details Added",HttpStatus.OK);



    }
}
