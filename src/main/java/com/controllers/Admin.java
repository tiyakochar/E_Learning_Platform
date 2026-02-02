package com.controllers;

import com.entities.Course;
import com.service.RegisterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/admin")

public class Admin {
    @Autowired
 RegisterService registerService;
    @PostMapping("/course")
    public HttpStatus create(@RequestBody Course course)
    {
        boolean b = registerService.create(course);
       return  b==true? HttpStatus.CREATED:HttpStatus.BAD_REQUEST;
    }
    @PutMapping("/course/{id}")
    public HttpStatus updateById(@PathVariable int id, @RequestBody Course course)
    {
        boolean b = registerService.updateById(id,course);
        return  b==true? HttpStatus.ACCEPTED:HttpStatus.BAD_REQUEST;
    }

    @DeleteMapping("/course/{id}")
    public HttpStatus  deleteById(@PathVariable int id)
    {
        boolean b=registerService.deleteById(id);
        return b==true?HttpStatus.ACCEPTED:HttpStatus.BAD_REQUEST;

    }
    @GetMapping("/course/{id}")
    public Course GetById(@PathVariable int id)
    {
              return registerService.GetById(id);
    }


    @GetMapping("/course")
    public List<Course> GetAllCourse()
    {
        return registerService.GetAllCourse();
    }

}
