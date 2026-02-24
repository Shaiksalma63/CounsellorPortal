package com.example.springmvc.service;

import java.util.List;

import com.example.springmvc.dto.EnqFilterRequestDto;
import com.example.springmvc.dto.EnquiryDto;
import com.example.springmvc.entity.Course;
import com.example.springmvc.entity.Enquiry;

public interface EnquiryService {
	public List<Course> getCourses();

	public boolean insertEnquiry(EnquiryDto enquiryDto, Integer counsellorId);

	public List<Enquiry> getAllEnquiries(Integer counsellorId);

	public List<Enquiry> getEnquiriesWithFilter(EnqFilterRequestDto filterDto, Integer counsellorId);

	public Enquiry getEnquiry(Integer enqId);

	public boolean updateEnquiry(EnquiryDto enquiry);
}
