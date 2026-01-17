package com.service;

import com.entities.User;
import com.repository.LoginRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LoginServiceImpl implements LoginService {
@Autowired
    public LoginRepo loginRepo;


    public String check_cred(String email,String pswd)
    {
        List<User> userList = loginRepo.getRoleByEmail(email);
        String role="";
        if(userList.isEmpty()){
        return  "No user found ";
        }
        if(userList.size()>1){return "unexpected error more than one user found with this id";}
        User user=userList.get(0);
        if(email.equals(user.getEmail())&&pswd.equals(user.getPswd()))
        {
            role= user.getRole();
        }
        return role;
    }

}
