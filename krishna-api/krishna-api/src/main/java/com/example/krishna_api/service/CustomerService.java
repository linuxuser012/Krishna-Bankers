package com.example.krishna_api.service;

import com.example.krishna_api.model.CustomerDetail;
import com.example.krishna_api.repo.CustomerRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
public class CustomerService {
    @Autowired
    CustomerRepo repo;

    private final String uploadDir = "/upload";

    public CustomerDetail savecustomer(CustomerDetail customer, MultipartFile image, MultipartFile thumbImage) throws Exception {

        Files.createDirectories(Paths.get(uploadDir));

        if(image!=null && !image.isEmpty()){
            String name = System.currentTimeMillis() + "_" + image.getOriginalFilename();
            Path path = Paths.get(uploadDir,name);
            Files.write(path,image.getBytes());
            customer.setImage(path.toString());
        }

        if(thumbImage!=null && !thumbImage.isEmpty()){
            String name = System.currentTimeMillis() + "_" + thumbImage.getOriginalFilename();
            Path path = Paths.get(uploadDir,name);
            Files.write(path,thumbImage.getBytes());
            customer.setThumbImage(path.toString());
        }

        return repo.save(customer);
    }
}
