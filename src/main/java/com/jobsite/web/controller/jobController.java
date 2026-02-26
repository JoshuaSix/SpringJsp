package com.jobsite.web.controller;

import com.jobsite.web.model.JobPost;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class jobController {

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
        return "success";
    }


//    @RequestMapping({"/viewalljobs"})
//    public String viewalljobs(){
//        return "viewalljobs";
//    }

}
