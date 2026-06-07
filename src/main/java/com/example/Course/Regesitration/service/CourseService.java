package com.example.Course.Regesitration.service;

import com.example.Course.Regesitration.model.Course;
import com.example.Course.Regesitration.model.CourseRegistory;
import com.example.Course.Regesitration.repository.CourseRegistoryRepo;
import com.example.Course.Regesitration.repository.CourseRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    @Autowired
    CourseRepo courseRepo;
    @Autowired
    CourseRegistoryRepo courseRegistoryRepo;

    public List<Course> availableCourses(){
   return courseRepo.findAll();
    }

    public  List<CourseRegistory> enrolledStudents() {
        return courseRegistoryRepo.findAll();
    }

    public void enrolledCourse(String name,String emailId,String courseName) {
        CourseRegistory courseRegistory = new CourseRegistory(name,emailId,courseName);
        courseRegistoryRepo.save(courseRegistory);
    }
}
