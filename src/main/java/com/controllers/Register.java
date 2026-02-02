package com.controllers;


import com.entities.User;
import com.repository.LoginRepo;
import com.service.LoginServiceImpl;
import com.service.SignUpService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController()
@RequestMapping("/elp")

public class Register{
      @Autowired
public LoginServiceImpl loginService;
    @Autowired
    public SignUpService signUpService;
    @GetMapping("/login")
    public String login(@RequestBody LoginCred cred) {

        if (loginService.check_cred(cred.email, cred.getPswd()).equals("No user found")) {
            return "Try to login again";
        } else if (loginService.check_cred(cred.email, cred.getPswd()).equals(
                "unexpected error more than one user found with this id")) {
            return "an unexpected error occured";
        } else if (loginService.check_cred(cred.email, cred.getPswd()).equals("")) {
            return "No user found with this email please provide correct email and pswd";
        }

      

return loginService.check_cred(cred.email, cred.getPswd());
    }

    @PostMapping("/signup")
    public HttpStatus signup(@Valid @RequestBody User user)
    {
        
          return  signUpService.saveUser(user)==true?HttpStatus.CREATED:HttpStatus.BAD_REQUEST;
   }
}
