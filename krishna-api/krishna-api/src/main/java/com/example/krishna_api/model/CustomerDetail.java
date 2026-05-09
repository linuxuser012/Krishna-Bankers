package com.example.krishna_api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class CustomerDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String cName;
    private String FatherName;
    private String SpouseName;
    private String phone;
    private String dateOfBirth;
    private String marrtialStatus;
    private String image;  //image path
    private String thumbImage; //thumbImage path

    private String gender;
    private String idType;
    private Integer idNumber;

    private String isView;
    private Integer pincode;
    private String country;
    private String state;
    private String city;
    private String houseNo;
    private String address;



}
