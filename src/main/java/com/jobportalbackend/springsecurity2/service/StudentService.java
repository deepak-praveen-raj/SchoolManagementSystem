package com.jobportalbackend.springsecurity2.service;

import com.jobportalbackend.springsecurity2.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @Autowired
    StudentRepository studentRepo;


    public int getAttendance(String student) {

        return studentRepo.getAttendance(student);



    }
}
