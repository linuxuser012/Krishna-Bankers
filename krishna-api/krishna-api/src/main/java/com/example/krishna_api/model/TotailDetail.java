package com.example.krishna_api.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class TotailDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String totalGrossWeight;
    private String totalNetWeight;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private CustomerDetail customer;

}
