package com.repository;

import com.entities.Enrollment;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class EnrollMapper implements RowMapper<Enrollment> {

    @Override
    public Enrollment mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new Enrollment(rs.getInt(2),rs.getInt(3),rs.getDate(4));
    }
}
