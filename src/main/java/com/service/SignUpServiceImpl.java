package com.service;

import com.entities.User;
import com.repository.SignUp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SignUpServiceImpl implements SignUpService{
    @Autowired
    SignUp signUprepo;
    public boolean saveUser(User user) {
        int row = signUprepo.save(user);
        if(row>0)
        {
            return true;
        }
       return false;
    }
}
