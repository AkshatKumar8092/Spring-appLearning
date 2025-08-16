package com.akshat.simpleWebApp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {


    @RequestMapping("/")
    public String greet(){
        return "Welcome to my simple web app!";
    }

    @RequestMapping("/about")
    public String aboutMe(){
        return "This is spring MVC application with a simple controller.";
    }

    @GetMapping("/test")
    public String test() {
        return "Application is running successfully!";
    }

}
