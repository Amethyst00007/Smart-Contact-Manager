package com.scm.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Controller 
public class PageController {
    
    @GetMapping("/home")
    public String home(Model model){
      
      model.addAttribute("name", "Substring Technologies");
      model.addAttribute("cllg", "Bpit");
      model.addAttribute("githubRepo","https://github.com/Amethyst00007");
      return "home";
    }

    @GetMapping("/about")
    public String about(){
      return "about";
    }

    @GetMapping("/services")
    public String services(){
      return "services";
    }

    @GetMapping("/contact")
    public String contact(){
      return "contact";
    }

    @GetMapping("/login")
    public String login(){
      return "login";
    }

     @GetMapping("/register")
    public String register(){
      return "register";
    }


    

}
