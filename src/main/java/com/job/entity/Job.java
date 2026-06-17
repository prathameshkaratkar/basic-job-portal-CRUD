package com.job.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Job {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable=false)
	private String title;
	
	@Column(nullable=false)
	private String description;
	
	private Double salary;
	private String location;
	
	@Enumerated(EnumType.STRING)
	private JobType jobType;
	
	private LocalDate postedDate;
	
	@Enumerated(EnumType.STRING)
	private JobStatus jobStatus;
	
	@ManyToOne
	@JoinColumn(name="company_id",nullable=false)
	private Company company;
	
}
