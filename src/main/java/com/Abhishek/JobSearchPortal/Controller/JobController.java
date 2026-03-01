package com.Abhishek.JobSearchPortal.Controller;

import com.Abhishek.JobSearchPortal.Entity.Job;
import com.Abhishek.JobSearchPortal.Repository.JobRepo;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/jobs")
public class JobController {

    @Autowired
    private JobRepo jobRepo;

    @GetMapping
    public List<Job> getAllJobs(@RequestParam(required = false) String skill){
        return skill==null?jobRepo.findAll():jobRepo.findBySkillsContainingIgnoreCase(skill);
    }
    @GetMapping("/{jobCode}")
    public Job getJobByJobcode(@PathVariable String jobCode){
        return jobRepo.findByjobCode(jobCode);
    }
    @PostMapping
    public ResponseEntity<Job> createJob(@RequestBody Job job){
        jobRepo.save(job);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Job> updateJob(@PathVariable ObjectId id,@RequestBody Job jobDetails){
        return jobRepo.findById(id).map(job -> {
            job.setJobCode(jobDetails.getJobCode());
            job.setSkills(jobDetails.getSkills());
            job.setExperience(jobDetails.getExperience());
            job.setDescription(jobDetails.getDescription());
            job.setLocation(jobDetails.getLocation());
            return ResponseEntity.ok(jobRepo.save(job));
        }).orElse(ResponseEntity.notFound().build());}

    @DeleteMapping
    public ResponseEntity<Job> deleteJob(@PathVariable ObjectId id) {
        jobRepo.deleteById(id);
        return new ResponseEntity<>(HttpStatus.OK);

    }
}


