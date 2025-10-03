package com.radhe.jobapp.controller;

import com.radhe.jobapp.model.JobPost;
import com.radhe.jobapp.service.JobPostService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class JobPostController {
    private final JobPostService service;
    public JobPostController(JobPostService service) { this.service = service; }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("jobs", service.getAll());
        return "home";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("job", new JobPost());
        return "addjob";
    }

    @PostMapping("/add")
    public String addJob(@ModelAttribute JobPost job) {
        service.save(job);
        return "success";
    }

    @GetMapping("/delete/{id}")
    public String deleteJob(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/";
    }
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("job", service.get(id));
        return "addjob";
    }
}