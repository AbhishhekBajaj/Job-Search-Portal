package com.Abhishek.JobSearchPortal.Repository;

import com.Abhishek.JobSearchPortal.Entity.Job;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface JobRepo extends MongoRepository<Job, ObjectId> {


    Job findByjobCode(String jobcode);
    List<Job> findBySkillsContainingIgnoreCase(String skill);
}
