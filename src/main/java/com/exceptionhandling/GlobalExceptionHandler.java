package com.exceptionhandling;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler extends Exception{

    @ExceptionHandler
    public Map<String, String> MethodArgumentNotValidHandler(MethodArgumentNotValidException e)
    {
        Map<String,String> error_map=new HashMap<>();
      e.getBindingResult().getFieldErrors().forEach(error->
              error_map.put(error.getField(),error.getDefaultMessage())
              );
      return error_map;


    }


}
