package com.job.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.job.Dto.JobRequestDto;
import com.job.entity.Job;
import com.job.entity.JobType;
import com.job.service.JobService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/job")
@RequiredArgsConstructor
public class JobController {
	private final JobService jobService;
	
	@PostMapping
	public ResponseEntity<?> createJob(@RequestBody JobRequestDto dto) {
		String saved = jobService.createJob(dto)
;		return ResponseEntity.status(HttpStatus.CREATED).body("Job Created Successfully...");
	}
	
	@GetMapping
	public ResponseEntity<?> getAllJobs() {
		List<Job> saved = jobService.getAllJobs();
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(saved);
	}
	
	@GetMapping("/{location}")
	public ResponseEntity<List<Job>> findByLocation(@PathVariable String location) {
		List<Job> saved = jobService.specifiedLocationJob(location);
		return ResponseEntity.status(HttpStatus.FOUND).body(saved);
	}
	
	@DeleteMapping("/{companyName}/type/{jobType}")
	public ResponseEntity<?>deleteJobs(@PathVariable String companyName, @PathVariable JobType jobType) {
		return ResponseEntity.ok(jobService.deleteJobsByCompanyAndJobType(companyName, jobType));
	}
	
	@PutMapping("/company/{companyId}/title/{title}/salary/{salary}")
	public ResponseEntity<?>updateSalary(@PathVariable Long companyId, @PathVariable String title, @PathVariable Double salary) {
		return ResponseEntity.ok(jobService.updatedSalary(companyId, title, salary));
	}
	
	@PatchMapping("/status/company/{companyName}/title/{title}")
	public ResponseEntity<?> updateJobStatus(@PathVariable String companyName, @PathVariable String title) {
		String result = jobService.updateJobStatusToUnavailable(companyName, title);
		return ResponseEntity.status(HttpStatus.OK).body(result);
	}
	
	
	
	

}
