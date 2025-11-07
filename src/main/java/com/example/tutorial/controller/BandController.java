package com.example.tutorial.controller;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Component
@Controller
@RequestMapping("/band") //이거 해주면 이 클래스에 있는 모든 메서드 매핑에 "/band" 경로 추가
public class BandController {

    @GetMapping("/band")
    public void bandGetHandler(){
        System.out.println("bandGetHandler called..");
    }

    @GetMapping("/new")
    public void bandNewGetHandler(){
        System.out.println("bandNewGetHandler called..");
    }

    @GetMapping("/{id}")
    public String bandSpecificGetHandler(@PathVariable(name="id") String id){
        System.out.println("id = " + id);
        System.out.println("bandSpecificGetHandler called..");
        return "/band/main";
    }

    @GetMapping("/{id}/post")
    public String bandSpecificPostGetHandler(@PathVariable(name="id") String id){
        System.out.println("id = " + id);
        System.out.println("bandSpecificPostGetHandler called..");
        return "/band/main";
    }

}
