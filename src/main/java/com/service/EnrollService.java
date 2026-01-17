package com.service;

import com.entities.Course;
import com.entities.Enrollment;

import java.util.List;

public interface EnrollService {
    public boolean enroll(Enrollment enrollment) ;


    public List<Course> getAllCourse() ;
}
