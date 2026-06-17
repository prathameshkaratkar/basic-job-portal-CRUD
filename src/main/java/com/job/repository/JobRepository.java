package com.job.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.job.entity.IndustryType;
import com.job.entity.Job;
import com.job.entity.JobStatus;
import com.job.entity.JobType;

import jakarta.transaction.Transactional;

@Repository
public interface JobRepository extends JpaRepository<Job, Long>{
	List<Job>findByLocation(String location);
	
	// delete jobs of specified job type and specific company
	int deleteByCompany_NameAndJobType(String name,JobType jobType);
	
	@Modifying
	@Transactional
	@Query("""
			update  Job j
			set j.salary = :salary
			where j.company.id = :id and j.title = :title
			""")
	int updateSalary(@Param("id") Long companyId,@Param("title") String title,@Param("salary") Double salary);
	
	
	List<Job>findByCompany_IndustryTypeAndSalaryGreaterThan(IndustryType industryType,Double salary);
	
	
	@Modifying
	@Transactional
	@Query("""
			update Job j 
			set j.jobStatus = :status
			where j.company.name= :name and j.title= :title
			""")
	int changeStatus(@Param("name") String name,@Param("title") String title,@Param("status") JobStatus jobStatus);
}
