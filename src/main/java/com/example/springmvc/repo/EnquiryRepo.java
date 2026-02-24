package com.example.springmvc.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.springmvc.entity.Enquiry;

public interface EnquiryRepo extends JpaRepository<Enquiry, Integer> {
	
	//public List<Enquiry> findByCounsellorId(Integer counsellorId);
	
	// select * from enq_tbl where counsellor_id=?
	public List<Enquiry> findByCounsellorCounsellorId(Integer counsellorId);

}