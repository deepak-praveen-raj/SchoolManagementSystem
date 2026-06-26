package com.jobportalbackend.springsecurity2.service;

import com.jobportalbackend.springsecurity2.model.Student;
import com.jobportalbackend.springsecurity2.repository.StudentRepository;
import com.jobportalbackend.springsecurity2.repository.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeacherService {

//    @Autowired
//    TeacherRepository teacherRepository;

    @Autowired
    StudentRepository studentRepository;


    public List<Student> getStudents() {

        return studentRepository.findAll();

    }

    public ResponseEntity<String> addStudent(Student student) {

        studentRepository.save(student);

        return new ResponseEntity<>( "Saved",HttpStatus.OK);





    }

    public ResponseEntity<Student> getStudentByName(String studentName) {

        Student studentDetail = studentRepository.findByStudentName(studentName);


        return new ResponseEntity<>(studentDetail,HttpStatus.OK);



    }
}
