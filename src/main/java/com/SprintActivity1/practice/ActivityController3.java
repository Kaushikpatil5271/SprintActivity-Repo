package com.SprintActivity1.practice;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ActivityController3 {
    @GetMapping("/task3")
    public String sprintActivity3(){
        return "helloo this is Jaaee";
    }
}
