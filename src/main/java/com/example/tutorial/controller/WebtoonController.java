package com.example.tutorial.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/webtoon")
public class WebtoonController {

    @GetMapping
    public String webtoonGetHandler(HttpServletRequest req) {
        String tab = req.getParameter("tab") == null ? "none" : req.getParameter("tab");
        System.out.println("tab: " + tab);

        return "webtoon/index";
    }

    @GetMapping("/list")
    public String webtoonListGetHandler(@RequestParam(required = false) String titleId) {
        System.out.println("titleId: " + titleId);

        return "webtoon/list";
    }

    /*
         1. @RequestParam(required = false) 로 해서 null 체크
         2. @RequestParam(defaultValue = "none")로 해서 체크
     */

    @GetMapping("/challenge")
    public String webtoonChallengeGetHandler(@RequestParam(defaultValue = "none") String genre) {
        System.out.println("genre: " + genre);
        return "webtoon/challenge";
    }

    @GetMapping("/detail")
    public String webtoonDetailGetHandler(@RequestParam(defaultValue = "-1") int titleId,
                                          @RequestParam(defaultValue = "-1") int no,
                                          @RequestParam(defaultValue = "") String week) {
        System.out.println("titleId: " + titleId + " | no: " + no + " | week: " + week);

        return "webtoon/detail";
    }

}
