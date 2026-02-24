package com.example.springmvc.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.springmvc.entity.Course;
import com.example.springmvc.repo.CourseRepo;
import com.example.springmvc.service.CourseService;
@Service
public class CourseServiceImpl  implements CourseService{

	@Autowired
	private CourseRepo courseRepo;

	@Override
	public List<Course> getCourses() {
		return courseRepo.findAll();
	}

}
