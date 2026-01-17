package com.repository;

import com.entities.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class LoginRepoImpl  implements LoginRepo{
    @Autowired
    JdbcTemplate jdbcTemplate;


    @Override
    public List<User> getRoleByEmail(String email) {
        String query="Select * from user where email=?";
        List<User> user_list;

          user_list = jdbcTemplate.query(query,new UserRowMapper(),email);
        return user_list;
    }
}
