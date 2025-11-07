package com.example.tutorial.controller;

import ch.qos.logback.core.model.Model;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Component
@Controller
@RequestMapping("/github")
public class GitHubController {

    @GetMapping("/{id}")
    public String gitHubUserHandler(@PathVariable String id, @RequestParam(required = false) String tab) {
        System.out.println("id: " + id);
        System.out.println("tab: " + tab);
        return "github/user";
    }

    @GetMapping("/{id}/{repository}")
    public String gitHubUserRepositoryHandler(@PathVariable String id, @PathVariable String repository) {
        System.out.println("id: " + id);
        System.out.println("repository: " + repository);
        return "github/repository";
    }
}
