package com.example.springmvc.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.springmvc.entity.Counsellor;

public interface CounsellorRepo  extends JpaRepository<Counsellor, Integer>{
	public Counsellor findByEmailAndPwd(String email, String pwd);

}
