package com.jobportalbackend.springsecurity2.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Getter
@Setter
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public int studentId;
    public String studentName;
    public String studentClass;
    public String studentGrade;
    public int attendance;

    public Student(String studentName, String studentClass, String studentGrade, int attendance){
        this.studentName = studentName;
        this.studentClass = studentClass;
        this.studentGrade = studentGrade;
        this.attendance = attendance;

    }


}
