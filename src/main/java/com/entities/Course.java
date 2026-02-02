package com.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.sql.Date;
import java.sql.Time;

@Entity
public class Course {

    @Id

    public int id ;
    public String title;
    public String description;
    public Time duration;

    public Course() {
    }

    public Course(int anInt, String string, Time duration, String rsString) {

        this.id = anInt;
        this.title = rsString;
        this.description = string;
        this.duration = duration;
    }

    public Course(String description, Time duration,String title) {
        this.description = description;
        this.title = title;
        this.duration = duration;
    }

    public Course(int id, String title, String description, Time duration) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.duration = duration;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Time getDuration() {
        return duration;
    }

    public void setDuration(Time duration) {
        this.duration = duration;
    }
}
