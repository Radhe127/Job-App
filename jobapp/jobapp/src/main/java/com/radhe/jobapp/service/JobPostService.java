package com.radhe.jobapp.service;

import com.radhe.jobapp.model.JobPost;
import com.radhe.jobapp.repository.JobPostRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class JobPostService {
    private final JobPostRepository repo;
    public JobPostService(JobPostRepository repo) { this.repo = repo; }
    public List<JobPost> getAll() { return repo.findAll(); }
    public JobPost save(JobPost job) { return repo.save(job); }
    public void delete(Long id) { repo.deleteById(id); }
    public JobPost get(Long id) { return repo.findById(id).orElse(null); }
}