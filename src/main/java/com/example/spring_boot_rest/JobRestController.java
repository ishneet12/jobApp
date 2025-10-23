package com.example.spring_boot_rest;

import com.example.spring_boot_rest.model.JobPost;
import com.example.spring_boot_rest.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class JobRestController {

    @Autowired
    private JobService service;

    @GetMapping("/Job")
    public List<JobPost> getAllJobs(){
        return service.getAllJobs();
    }
    @GetMapping("/Job/{PostId}")
    public JobPost getJob(@PathVariable int PostId ){
        return service.getJob(PostId);
    }

    @GetMapping("/Job/keyword/{keyword}")
    public List<JobPost> searchByKeyword(@PathVariable("keyword") String keyword){
        return service.search(keyword);
    }

    @PostMapping("/Job")
    public void postJob(@RequestBody JobPost jobPost){
        service.addJobPost(jobPost);
    }

    @PutMapping("/Job")
    public JobPost updateJob(@RequestBody JobPost jobPost){
        service.updateJob(jobPost);
        return service.getJob(jobPost.getPostId());
    }

    @DeleteMapping("/Job/{postId}")
    public String deleteJob(@PathVariable int postId){
        service.deleteJob(postId);
        return "Delete Job";
    }

    @GetMapping("load")
    public String loadData(){
        service.load();
        return "success";
    }

}
