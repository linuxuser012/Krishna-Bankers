package com.example.krishna_api.service;

import com.example.krishna_api.model.LoginRequest;
import com.example.krishna_api.model.UserDetail;
import com.example.krishna_api.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class UserService {
    @Autowired
    UserRepo repo;

    public Map<String, Object> saveuser(UserDetail user) {
        Optional<UserDetail> optionaluser = repo.findByEmail(user.getEmail());

        if(optionaluser.isPresent()){
            Map<String,Object> error = new HashMap<>();
            error.put("status","ERROR");
            error.put("message","Existing user");
            return error;
        }

        repo.save(user);
        Map<String,Object> success = new HashMap<>();
        success.put("status","SUCCESS");
        success.put("message","signup successfully");
        return success;

    }

    public Map<String, Object> loginuser(LoginRequest request) {
        Optional<UserDetail> optional = repo.findByEmail(request.getEmail());

        if(optional.isEmpty()){
            Map<String,Object> error = new HashMap<>();
            error.put("status","ERROR");
            error.put("message","user not found");
            return error;
        }
        UserDetail user = optional.get();

        if(!user.getPassword().equals(request.getPassword())){
            Map<String,Object> error = new HashMap<>();
            error.put("status","ERROR");
            error.put("message","Incorrect Password");
            return error;

        }

        Map<String, Object> response = new HashMap<>();
        response.put("status", "SUCCESS");
        response.put("message", "Login successful");
        response.put("firstName", user.getFirstName());
        response.put("email", user.getEmail());
        return response;


    }


}
