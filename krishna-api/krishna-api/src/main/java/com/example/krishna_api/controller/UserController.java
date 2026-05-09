package com.example.krishna_api.controller;

import com.example.krishna_api.model.LoginRequest;
import com.example.krishna_api.model.UserDetail;
import com.example.krishna_api.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class UserController {

    @Autowired
    UserService service;

    @PostMapping("/signUpUser")
    public Map<String,Object> saveuser(@RequestBody UserDetail user){

        return service.saveuser(user);

    }
    @PostMapping("/login")
    public Map<String,Object> loginuser(@RequestBody LoginRequest request){
        return service.loginuser(request);
    }
}
