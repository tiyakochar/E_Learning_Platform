package com.service;

import com.entities.Course;
import com.entities.Enrollment;
import com.repository.EnrollRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class EnrollServiceImpl implements EnrollService {
    @Autowired
    EnrollRepo enrollRepo;
    public boolean enroll(Enrollment enrollment) {
        int enroll = enrollRepo.enroll(enrollment);
        return enroll>0?true:false;
    }



    @Override
    public List<Course> getAllCourse() {
        List<Course> allCourse = enrollRepo.getAllCourse();

        return allCourse;
    }
}
