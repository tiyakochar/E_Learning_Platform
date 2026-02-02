package com.service;

import com.entities.Course;
import com.repository.RegisterRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.IncorrectResultSizeDataAccessException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class RegisterServcieImpl implements RegisterService{
    @Autowired
    RegisterRepo registerRepo;
    public boolean create(Course course) {
        int i = registerRepo.create(course);
        if(i>0)
        {
            return true;
        }
        return false;
    }


    Course courses=null;
    @Override
    public boolean updateById(int id, Course course) {
try {
    courses = registerRepo.GetById(id);
}
catch(IncorrectResultSizeDataAccessException e)
{
    courses=null;
}
    int i=0;
      if(courses!=null)
      {

          i = registerRepo.updateById(id, course);
      }
      else {
          return false;
      }


        return i>0?true:false;
    }

    @Override
    public boolean deleteById(int id) {
        int i = registerRepo.deleteById(id);
        return i>0?true:false;
    }

    @Override
    public Course GetById(int id) {
       Course course=registerRepo.GetById(id);
        return  course;

    }

    @Override
    public List<Course> GetAllCourse() {
        List<Course> courseList=registerRepo.GetAllCourse();
        return courseList;
    }
}
