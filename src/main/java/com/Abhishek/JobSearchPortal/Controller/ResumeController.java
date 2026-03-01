package com.Abhishek.JobSearchPortal.Controller;

import com.Abhishek.JobSearchPortal.Entity.Job;
import com.Abhishek.JobSearchPortal.Repository.JobRepo;
import org.apache.tika.Tika;
import org.apache.tika.exception.TikaException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/resume")
public class ResumeController {

    @Autowired
    private JobRepo jobRepo;

    @PostMapping("/parse")
    public List<Job> parseResume(@RequestParam("file") MultipartFile file) throws IOException, TikaException {


        Tika tika = new Tika();
        String content = tika.parseToString(file.getInputStream());  // ✅ Properly extracts text from .docx, pdf, etc.
        Set<String> resumeSkills = extractSkills(content);
        System.out.println("Extracted skills: " + resumeSkills);

        return jobRepo.findAll().stream()
                .filter(job -> resumeSkills.stream()
                        .anyMatch(skill -> job.getSkills().toLowerCase().contains(skill.toLowerCase())))
                .collect(Collectors.toList());
    }
    private Set<String> extractSkills(String content) {
        List<String> knownSkills = List.of("Java", "Spring", "MySQL", "REST", "AWS", "Microservices");
        Set<String> skillsFound = new HashSet<>();
        for (String skill : knownSkills) {
            if (content.toLowerCase().contains(skill.toLowerCase())) {
                skillsFound.add(skill);
            }
        }
        return skillsFound;
    }
}
