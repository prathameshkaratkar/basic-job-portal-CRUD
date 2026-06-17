package com.job.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.job.entity.Company;
import com.job.service.CompanyService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/company")
@RequiredArgsConstructor
public class CompanyController {

	private final CompanyService companyService;
	
	@PostMapping
	public ResponseEntity<?>createCompany(@RequestBody Company company) {
		Company saved = companyService.createCompany(company);
		return ResponseEntity.status(HttpStatus.CREATED).body(saved);
	}
	
	
	@GetMapping
	public ResponseEntity<?> getAllCompanies() {
		List<Company> saved = companyService.getAllCompanies();
		return ResponseEntity.status(HttpStatus.OK).body(saved);
	}
}
