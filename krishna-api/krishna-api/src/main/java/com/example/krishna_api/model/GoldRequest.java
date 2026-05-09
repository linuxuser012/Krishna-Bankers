package com.example.krishna_api.model;

import lombok.Data;

import java.util.List;

@Data
public class GoldRequest {

    private List<GoldDTO> goldDetail;
    private List<loanDetailDTO> loandetailDTO;
    private totalWeightDTO totalweightDTO;
}
