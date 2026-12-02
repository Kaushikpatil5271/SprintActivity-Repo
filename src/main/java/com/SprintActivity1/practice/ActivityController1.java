package com.SprintActivity1.practice;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ActivityController1 {

    @GetMapping("/new")
    public String sprintActivity(){
        return "Hello This is Ankit Raj";
    }

}
