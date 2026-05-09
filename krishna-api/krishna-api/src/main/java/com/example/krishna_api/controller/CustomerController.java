package com.example.krishna_api.controller;

import com.example.krishna_api.model.CustomerDetail;
import com.example.krishna_api.model.GoldDetail;
import com.example.krishna_api.model.GoldRequest;
import com.example.krishna_api.service.CustomerService;
import com.example.krishna_api.service.GoldService;
import com.example.krishna_api.service.LoanService;
import com.example.krishna_api.service.TotalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class CustomerController {

    @Autowired
    CustomerService service;
    GoldService goldService;
    LoanService loanService;
    TotalService totalService;

    @PostMapping("/loansubmit")
    public ResponseEntity<?> savecustome(@RequestPart("data") String customerJson,
                                         @RequestPart("goldData") String golddataJson,
                                         @RequestPart("image") MultipartFile image,
                                         @RequestPart("thumbImage") MultipartFile thumbImage,
                                         @RequestPart("goldUmage") List<MultipartFile> goldImages){

        try {
            ObjectMapper objectMapper = new ObjectMapper();

            CustomerDetail customerDetail = objectMapper.readValue(customerJson,CustomerDetail.class);

            GoldRequest request = objectMapper.readValue(golddataJson, GoldRequest.class);

            CustomerDetail saved = service.savecustomer(customerDetail, image, thumbImage);

            List<GoldDetail> goldsaved= goldService.addgolddetail(request,saved,goldImages);

            loanService.addloandetail(request,saved);


        }
        catch (Exception e){
            return ResponseEntity.internalServerError().build();

        }



        return null;
    }

}
