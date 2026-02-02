package com.repository;

import com.entities.Course;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public class RegisterRepoImpl implements RegisterRepo {
    @Autowired
    JdbcTemplate jdbcTemplate;
    public  int create(Course course) {
        String query="Insert into course(id,description,title,,duration) values(?,?,?,?)";
        int update = jdbcTemplate.update(query, course.getId(), course.getDescription(), course.getTitle(), course.getDuration());
          return update;

    }

    @Override
    public int updateById(int id, Course course) {
        String query="update course set  description=?,duration=?,title=? where id=?";
        int update = jdbcTemplate.update( query, course.getDescription(),course.getDuration(),course.getTitle(),id);
           return update;
    }

    @Override
    public int deleteById(int id) {
        String query="delete from course where id=?";
        int update = jdbcTemplate.update(query,id);
        return update;
    }

    @Override
    public List<Course> GetAllCourse() {
        String query="Select * from course";
        List<Course> query1 = jdbcTemplate.query(query, new CourseRowMapper());
        return query1;
    }

    @Override
    public Course GetById(int id) {
           String query="Select * from course where id=?";
   Course query1= jdbcTemplate.queryForObject(query, new CourseRowMapper(),id);
             return query1;
    }
}
