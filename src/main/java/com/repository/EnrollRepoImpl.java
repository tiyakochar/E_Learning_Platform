package com.repository;

import com.entities.Course;
import com.entities.Enrollment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
 @Repository
public class EnrollRepoImpl implements EnrollRepo {
    @Autowired
    JdbcTemplate jdbcTemplate;

    public int enroll(Enrollment enrollment) {
        String query = "Insert into enrollment(c_id,enrollment_at,u_id) values(?,?,?)";
        int update = jdbcTemplate.update(query, enrollment.getC_id(), enrollment.getEnrollment_at(),enrollment.getU_id());
        return update;

    }

    @Override
    public List<Course> getAllCourse() {
        String query = "Select * from course";
        List<Course> lc = jdbcTemplate.query(query, new CourseRowMapper());
        return lc;
    }

}

