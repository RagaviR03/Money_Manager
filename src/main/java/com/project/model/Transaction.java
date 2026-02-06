package com.project.model;


import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "transactions")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Transaction {

    @Id
    private String id;

    private String type;
    private Double amount;
    private String category;
    private String division;
    private String description;
    private String accountId;

    private LocalDateTime transactionDate;
    private LocalDateTime createdAt;
}


