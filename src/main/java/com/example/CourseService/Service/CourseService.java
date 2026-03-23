package com.example.CourseService.Service;

import com.example.CourseService.Model.Course;
import com.example.CourseService.Repository.CourseRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {
    @Autowired
    private CourseRepo repo;

    public Course addcourse(Course course){
        return repo.save(course);
    }

    public List<Course> getAllCourses(){
        return repo.findAll();
    }

    public Course getCourseById(int id){
        return repo.findById(id).orElse(null);
    }
    public void DeleteCourse(int id){
        repo.deleteById(id);
    }
    public List<Course> getCoursesByUserId(int user_id){
        return repo.findByUserId(user_id);
    }


}
