package com.example.springmvc.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.springmvc.entity.Course;

public interface CourseRepo extends JpaRepository<Course, Integer>{

}
