package com.example.krishna_api.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class GoldDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String goldid;
    private String goldtype;
    private String noofitems;
    private String goldweight;
    private String purity;
    private String netweight;
    private String description;
    private String images;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private CustomerDetail customer;

}
