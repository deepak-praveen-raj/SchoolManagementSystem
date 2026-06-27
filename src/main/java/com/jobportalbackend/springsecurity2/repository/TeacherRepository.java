package com.jobportalbackend.springsecurity2.repository;

import com.jobportalbackend.springsecurity2.model.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TeacherRepository extends JpaRepository<Teacher, Integer>{
}
