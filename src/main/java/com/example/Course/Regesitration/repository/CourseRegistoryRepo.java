package com.example.Course.Regesitration.repository;

import com.example.Course.Regesitration.model.CourseRegistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRegistoryRepo extends JpaRepository<CourseRegistory,Integer> {

}
