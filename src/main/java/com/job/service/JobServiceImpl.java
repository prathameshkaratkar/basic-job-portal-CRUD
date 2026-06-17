package com.job.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.job.Dto.JobRequestDto;
import com.job.entity.Company;
import com.job.entity.Job;
import com.job.entity.JobStatus;
import com.job.entity.JobType;
import com.job.repository.CompanyRepository;
import com.job.repository.JobRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class JobServiceImpl implements JobService{
	
	private final JobRepository jobRepository;
	private final CompanyRepository companyRepository;
	

	@Override
	public String createJob(JobRequestDto dto) {
		Company company = companyRepository.findById(dto.getCompanyId()).orElseThrow(()-> new RuntimeException("Company not exists"));
		
		Job job = new Job();
		job.setTitle(dto.getTitle());
		job.setDescription(dto.getDescription());
		job.setSalary(dto.getSalary());
		job.setLocation(dto.getLocation());
		job.setJobType(dto.getJobType());
		job.setCompany(company);
		job.setPostedDate(LocalDate.now());
		job.setJobStatus(JobStatus.AVAILABLE);
		
		jobRepository.save(job);
		return "successfully created job";
	}


	@Override
	public List<Job> specifiedLocationJob(String location) {
		List<Job> saved = jobRepository.findByLocation(location);
		return saved;
	}


	@Override
	public List<Job> getAllJobs() {
		List<Job> saved = jobRepository.findAll();
		return saved;
	}


	@Override
	public String deleteJobsByCompanyAndJobType(String companyName, JobType jobType) {
		int count = jobRepository.deleteByCompany_NameAndJobType(companyName, jobType );
		if(count == 0) {
			throw new RuntimeException("No matching jobs found");
		}
		
		return count + "jobs deleted successfully...";
	}


	@Override
	public String updatedSalary(Long companyId, String title, Double salary) {
		int count = jobRepository.updateSalary(companyId, title, salary);
		if(count == 0) {
			throw new RuntimeException("Invalid details");
		}
		return count + " is updated successfully...";
	}


	@Override
	public String updateJobStatusToUnavailable(String companyName, String title) {
		int updated = jobRepository.changeStatus(companyName, title, JobStatus.UNAVAILABLE);
		if(updated == 0) {
			throw new RuntimeException("No matching job found to update status");
		}
		return "Job status updated to UNAVAILABLE";
	}
	
}
