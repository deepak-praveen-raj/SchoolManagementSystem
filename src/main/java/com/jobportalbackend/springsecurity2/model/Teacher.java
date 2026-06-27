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
public class Teacher {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int teacherId;
    private String teacherName;
    private String qualification;
    private String section;
    private String handlingSubject;


    public Teacher(String teacherName, String qualification, String section,String handlingSubject) {
        this.teacherName = teacherName;
        this.qualification = qualification;
        this.section = section;
        this.handlingSubject=handlingSubject;
    }



}
