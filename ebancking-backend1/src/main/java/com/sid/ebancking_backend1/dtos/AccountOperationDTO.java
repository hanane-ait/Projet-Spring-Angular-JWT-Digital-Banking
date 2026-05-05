package com.sid.ebancking_backend1.dtos;

import com.sid.ebancking_backend1.entities.BankAccount;
import com.sid.ebancking_backend1.enums.OperationType;
import jakarta.persistence.*; //pour mapper avec bd
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
public class AccountOperationDTO {

    private Long id;
    private Date operationDate;
    private double amount;

    private OperationType type;

    private String description;


}
