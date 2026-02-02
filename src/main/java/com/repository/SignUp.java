package com.repository;

import com.entities.User;
import org.springframework.http.HttpStatus;

public interface SignUp {
    public int save(User user);
}
