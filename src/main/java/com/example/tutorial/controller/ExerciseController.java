package com.example.tutorial.controller;

import com.example.tutorial.request.LoginRequest;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/exercise")
public class ExerciseController {

    @GetMapping("/login")
    public String loginGetHandler(HttpServletRequest req, @RequestParam(required = false) String pw) {
        String id = req.getParameter("id");
        return "exercise/login";
    }

    @PostMapping("/login")
    public String loginProceedHandler(@ModelAttribute LoginRequest loginRequest) {
        System.out.println("id: " + loginRequest.getId());
        System.out.println("pw: " + loginRequest.getPw());
        System.out.println("agree: " + loginRequest.isAgree());
        return "redirect:/exercise/login";
    }

    /*
    @PostMapping("/login")
    public String exercisePostHandler(@RequestParam(required = false) String id,
                                      @RequestParam(defaultValue = "") String pw) {
        System.out.println("id: " + id);
        System.out.println("pw: " + pw);
        return "redirect:/exercise/login";
    }
    */
}
