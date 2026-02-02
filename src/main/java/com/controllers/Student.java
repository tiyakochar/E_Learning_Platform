package com.controllers;


import com.entities.Course;
import com.entities.Enrollment;
import com.service.EnrollService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping ("/student")
public class Student {
    @Autowired
EnrollService enrollService;

    @PostMapping("/enroll")
    public HttpStatusCode enroll(@RequestBody Enrollment enrollment)
    {
        boolean enroll = enrollService.enroll(enrollment);
         return enroll==true? HttpStatus.CREATED:HttpStatus.BAD_REQUEST;
    }
    @GetMapping("/course")
    public List<Course> getAllCourse()
    {
      return enrollService.getAllCourse();

    }

}
