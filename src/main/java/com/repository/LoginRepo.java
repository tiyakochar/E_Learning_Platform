package com.repository;

import com.entities.User;

import java.util.List;

public interface LoginRepo {
    public List<User> getRoleByEmail(String email);
}
