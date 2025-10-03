package com.radhe.jobapp.repository;

import com.radhe.jobapp.model.JobPost;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobPostRepository extends JpaRepository<JobPost, Long> {}