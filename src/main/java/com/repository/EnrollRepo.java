package com.repository;

import com.entities.Course;
import com.entities.Enrollment;

import java.util.List;

public interface EnrollRepo {

    public int enroll(Enrollment enrollment);
    public List<Course> getAllCourse();

}
