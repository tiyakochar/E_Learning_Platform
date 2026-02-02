package com.repository;

import com.entities.Course;

import java.util.List;

public interface RegisterRepo {

    public int create(Course course);
    public int updateById(int id, Course course);
    public int deleteById(int id);
    public List<Course> GetAllCourse();
    public Course GetById(int id);
}
