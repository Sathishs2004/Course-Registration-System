package com.example.Course.Regesitration.controller;

import com.example.Course.Regesitration.model.Course;
import com.example.Course.Regesitration.model.CourseRegistory;
import com.example.Course.Regesitration.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5500")
public class CourseController {
   @Autowired
    CourseService courseService;

    @GetMapping("courses")
    public List<Course> availableCourses(){
        return courseService.availableCourses();
    }

    @GetMapping("courses/enrolled")
    public List<CourseRegistory> enrolledStudents(){
        return courseService.enrolledStudents();
    }

    @PostMapping("courses/register")
    public String enrolledCourses(@RequestParam("name") String name,
                                  @RequestParam("emailId") String emailId,
                                  @RequestParam("courseName") String courseName) {
        courseService.enrolledCourse(name,emailId,courseName);
        return "Congratulations!" + name +  "Enrolled successful for" + courseName;


    }

}
