package com.cfs.SecurityP04.controller;


import com.cfs.SecurityP04.UserListRequest;
import com.cfs.SecurityP04.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class DemoController {


    @Autowired
    private UserService service;


    @PostMapping("/addUsers")
    public String addUsers(@RequestBody UserListRequest request)
    {
        service.saveUsers(request.getUsers());
        return "Users add Successfully";
    }

    @GetMapping("/public")
    public String publicMethod(){
        return "This is my public method";
    }

    @GetMapping("/admin")
    public String adminMethod(){
        return "This is my admin method";
    }

    @GetMapping("/user")
    public String userMethod(){
        return "This is my User method";
    }
}
