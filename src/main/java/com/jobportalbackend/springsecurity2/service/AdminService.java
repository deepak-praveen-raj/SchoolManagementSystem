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
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {


    @Autowired
    private TeacherRepository teacherRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private AdminRepository adminRepository;


    BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder(12);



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

    public void addUser(User user) {

//        System.out.println(user.getUsername());


        user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));

//        System.out.println(user.getUsername());

        adminRepository.save(user);



    }
}
