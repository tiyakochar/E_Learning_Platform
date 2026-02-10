package com.dtos;

import jakarta.persistence.Id;
import lombok.Data;

import java.sql.Time;
@Data
public class CourseRequestDto {
    public int id ;
    public String title;
    public String description;
    public Time duration;
}
