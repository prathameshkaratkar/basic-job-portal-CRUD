package com.job.service;

import java.util.List;

import com.job.Dto.JobRequestDto;
import com.job.entity.Job;
import com.job.entity.JobType;

public interface JobService {
	String createJob(JobRequestDto dto);
	
	List<Job> specifiedLocationJob(String location);
	List<Job> getAllJobs();
	String deleteJobsByCompanyAndJobType(String companyName,JobType jobType);
	
	String updatedSalary(Long companyId, String title, Double salary);
	
	String updateJobStatusToUnavailable(String companyName,String title);
	
}
