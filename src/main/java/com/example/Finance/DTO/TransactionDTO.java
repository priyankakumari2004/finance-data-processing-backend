package com.example.Finance.DTO;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class TransactionDTO {

    @NotNull
    @Positive
    private Double amount;

    @NotNull
    private String category;

    @NotNull
    private String type;
}