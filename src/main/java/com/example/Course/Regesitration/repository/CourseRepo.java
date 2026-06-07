package com.example.Course.Regesitration.repository;

import com.example.Course.Regesitration.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepo extends JpaRepository<Course,String>{
}
