package com.project.dto;


import lombok.Data;

@Data
public class TransactionRequest {

    private Double amount;
    private String category;
    private String division; // OFFICE / PERSONAL
    private String description;
    private String accountId;
}

