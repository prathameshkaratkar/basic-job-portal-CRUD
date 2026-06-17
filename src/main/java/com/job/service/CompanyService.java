package com.job.service;

import java.util.List;

import com.job.entity.Company;

public interface CompanyService {
	Company createCompany(Company company);
	List<Company> getAllCompanies();
	
	
}
