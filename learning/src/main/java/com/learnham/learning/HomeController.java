package com.learnham.learning;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HomeController {
    @Value("${spring.application.name}") //injects the value of the property into the variable
    private String appName;
    @RequestMapping("/") //maps to the root of the web app(this method is called when the root is accessed)
    public String index(){
        System.out.println("Application Name: " + appName);
        return "index.html";
    }
}
