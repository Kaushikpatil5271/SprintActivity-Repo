package com.SprintActivity1.practice;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ActivityController {

    @GetMapping("/demo")
    public String sprintActivity(){
        return "helloo this is kaushik";
    }


}
