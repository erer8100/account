package com.rhee.schedule.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class MainController {
  @RequestMapping("/tables")
  public String tables() {
    return "/tables";
  }
  
  @RequestMapping("/register")
  public String register() {
    return "/register";
  }
  
  @RequestMapping("/cards")
  public String cards() {
    return "/cards";
  }
}
