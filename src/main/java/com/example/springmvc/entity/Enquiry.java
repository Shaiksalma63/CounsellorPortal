package com.example.springmvc.entity;

import jakarta.persistence.Entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.*;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Setter
@Getter

public class Enquiry {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)

	private Integer enqId;

	private String stuName;
	private String stuPhno;
	private String classMode;
	private String enqStatus;
	@ManyToOne
	@JoinColumn(name = "course_id")
	private Course course;
	@ManyToOne
	@JoinColumn( name= "counsellorId")
	private Counsellor counsellor;
	@CreationTimestamp
	private LocalDateTime createdAt;

	@UpdateTimestamp
	private LocalDateTime updatedAt;
}
