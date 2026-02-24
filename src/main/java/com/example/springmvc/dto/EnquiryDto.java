package com.example.springmvc.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
public class EnquiryDto {

	private Integer enqId;
	private String stuName;
	private String stuPhno;
	private String classMode;
	private String enqStatus;
	private Integer courseId;
	
}