package com.repository;

import com.entities.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class SignUpImpl implements SignUp{
    @Autowired
    JdbcTemplate jdbcTemplate;

    public int save(User user) {
        String query="Insert into user (email,pswd,role) values(?,?,?)";
        int update = jdbcTemplate.update(query, user.getEmail(), user.getPswd(), user.getRole());
        return update;
    }
}
