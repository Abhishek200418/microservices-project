package com.example.CourseService.Controller;

import com.example.CourseService.Model.Course;
import com.example.CourseService.Service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CourseController {
    @Autowired
    private CourseService service;
    @PostMapping("Course")
    public Course addCourse(@RequestBody Course course){
        return service.addcourse(course);
    }
    @GetMapping("Course")
    public List<Course> getcourses(){
        return service.getAllCourses();
    }
    @GetMapping("Course/{id}")
    public Course getcoursebyid(@PathVariable int id){
        return service.getCourseById(id);
    }
    @DeleteMapping("course/{id}")
    public void Delete(@PathVariable int id){
        service.DeleteCourse(id);
    }

    @GetMapping("course/user/{user_id}")
    public List<Course> getcourseid(@PathVariable int user_id){
        return service.getCoursesByUserId(user_id);
    }
}
