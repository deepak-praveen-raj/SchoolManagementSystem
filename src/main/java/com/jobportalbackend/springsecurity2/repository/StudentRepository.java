package com.jobportalbackend.springsecurity2.repository;

import com.jobportalbackend.springsecurity2.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student,Integer> {

    @Query("SELECT s.attendance FROM Student s WHERE s.studentName = :student")
    int getAttendance(@Param("student") String student);

    Student findByStudentName(String studentName);
}
