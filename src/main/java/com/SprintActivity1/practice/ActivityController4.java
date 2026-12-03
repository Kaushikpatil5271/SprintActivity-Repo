package com.SprintActivity1.practice;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ActivityController4{
    @GetMapping("/task4")
    public String sprintActivity3(){
        return "Hey!! This is TANISHA!";
    }
}
