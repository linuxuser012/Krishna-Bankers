package com.example.krishna_api.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class LoanDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String interestrate;
    private String duration;
    private String actualamount;
    private String amounttogive;
    private String interestamount;
    private String totalpayable;

    @ManyToOne
    @JoinColumn(name="gold_id")
    private GoldDetail gold;
}
