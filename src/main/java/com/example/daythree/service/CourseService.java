package com.example.daythree.service;

import com.example.daythree.model.Course;
import com.example.daythree.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {
    public Object showFormForUpdate;
    @Autowired
    CourseRepository courseRepository;

    public List<Course> getAllCourses(){
        return courseRepository.findAll();
    }
    public void saveCourse(Course course){
        courseRepository.save(course);
    }


    public Course getCourseById(int id) {
        return courseRepository.findById(id).orElse(null);
    }
    public void deleteCourse(int id) {
        courseRepository.deleteById(id);
    }
}
