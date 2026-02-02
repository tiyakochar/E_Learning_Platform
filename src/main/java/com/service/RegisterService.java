package com.service;

import com.entities.Course;

import java.util.List;
import java.util.Optional;

public interface RegisterService {


    public boolean create(Course course);
    public boolean updateById(int id, Course course);
    public boolean deleteById(int id);
    public Course GetById(int id);
    public List<Course> GetAllCourse();
}
