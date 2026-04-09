package com.example.Ex_Handlin_SpringBoot_App.restcont;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetRestController {

   @GetMapping("/greet")
    public  String getGreetMsg(){
        int i = 10 / 0;
        return "Good Morning";
    }
}
