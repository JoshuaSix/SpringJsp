package com.jobsite.web.service;

import com.jobsite.web.model.JobPost;
import com.jobsite.web.repository.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {

    @Autowired
    private JobRepo repo;

    public void addJob(JobPost jobPost) {
        repo.addJob(jobPost);
    }

    public List<JobPost> getallJob() {
        System.out.println("in getall service");
         return repo.getAllJobs();
    }

}
