package com.example.tutorial.controller;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Component
@Controller
public class IndexController {

    @GetMapping("/index")
    public void indexHandler(){
        System.out.println("indexHandler called...");
    }
}
