package com.example.demo.service;

import com.example.demo.model.Course;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class CourseService {

    private Map<Integer, Course> courseMap = new HashMap<>();

    // Add course
    public Course addCourse(Course course) {
        courseMap.put(course.getCourseId(), course);
        return course;
    }

    // Get all courses
    public List<Course> getAllCourses() {
        return new ArrayList<>(courseMap.values());
    }

    // Get course by id
    public Course getCourseById(int id) {
        return courseMap.get(id);
    }

    // Update course
    public Course updateCourse(int id, Course course) {
        if(courseMap.containsKey(id)){
            courseMap.put(id, course);
            return course;
        }
        return null;
    }

    // Delete course
    public boolean deleteCourse(int id){
        return courseMap.remove(id) != null;
    }

    // Search by title
    public List<Course> searchByTitle(String title){
        List<Course> result = new ArrayList<>();

        for(Course c : courseMap.values()){
            if(c.getTitle().equalsIgnoreCase(title)){
                result.add(c);
            }
        }

        return result;
    }
}