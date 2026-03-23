package com.example.CourseService.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.time.LocalTime;
@Entity
public class Course {
    @Id
 private int id;
 private  int User_id;
 private String courseName;
 private LocalTime time;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUser_id() {
        return User_id;
    }

    public void setUser_id(int user_id) {
        User_id = user_id;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public LocalTime getTime() {
        return time;
    }

    public void setTime(LocalTime time) {
        this.time = time;
    }
}
