package com.job.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.job.entity.Company;
import com.job.repository.CompanyRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class CompanyServiceImpl implements CompanyService{
	
	private final CompanyRepository companyRepository;

	@Override
	public Company createCompany(Company company) {
		Company saved = companyRepository.save(company);
		return saved;
	}

	@Override
	public List<Company> getAllCompanies() {
		List<Company> saved = companyRepository.findAll();
		return saved;
	}
	
}
