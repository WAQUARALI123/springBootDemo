package com.springBoot.learn.demo.controller;

import com.springBoot.learn.demo.entity.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RequestMapping("/api")
@RestController
public class HomeController {

    @GetMapping("/hello")
    public String sayHello(){

        return "Hello World!";
    }


//@GetMapping("/user")
  @RequestMapping("/u")

public User getUser(){

    User user = new User(1, "abc" ,"a@gmil.com");

    return user;
}

}