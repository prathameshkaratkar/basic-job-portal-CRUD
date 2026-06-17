package com.job.Dto;


import com.job.entity.JobType;

import lombok.Data;

@Data
public class JobRequestDto {
	private Long companyId;
	private String title;
	private String description;
	private Double salary;
	private String location;
	private JobType jobType;
//	private LocalDate postedDate;
//	private JobStatus jobStatus;
	
}
