package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller 
public class HomeController {
@GetMapping ("/check") 
@ResponseBody 
public String home(@RequestParam int input) {
    if(input>=18) return "Valid";
    else return "Invalid";
}
}