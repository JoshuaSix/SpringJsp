package com.jobsite.web.controller;

import com.jobsite.web.model.JobPost;
import com.jobsite.web.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;


import java.util.List;

@Controller
public class  jobController {

    @Autowired
    private JobService service;

    @GetMapping({"/","home"})
    public String home(){
        return "home";
    }

    @GetMapping("addjob")
    public String addjob(){
        return "addjob";
    }


    @PostMapping ("handleForm")
    public String handleForm(JobPost jobPost){
        service.addJob(jobPost);
        return "success";
    }


    @GetMapping("viewalljobs")
    public String viewalljobs(Model model){
       List<JobPost> jobPostList = service.getallJob();
       System.out.println(jobPostList);
       model.addAttribute("jobPosts",jobPostList);


        return "viewalljobs";
    }

}
