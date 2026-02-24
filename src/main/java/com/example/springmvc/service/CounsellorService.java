package com.example.springmvc.service;

import com.example.springmvc.dto.DashboardResponseDto;
import com.example.springmvc.entity.Counsellor;

public interface CounsellorService {
	public Counsellor login(String email, String pwd);

	public boolean register(Counsellor counsellor);

	public DashboardResponseDto getDashboardInfo(Integer counsellorId);

}
