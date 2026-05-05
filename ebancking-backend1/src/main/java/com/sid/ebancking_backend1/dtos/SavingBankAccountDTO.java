package com.sid.ebancking_backend1.dtos;

import com.sid.ebancking_backend1.entities.AccountOperation;
import com.sid.ebancking_backend1.entities.Customer;
import com.sid.ebancking_backend1.enums.AccountStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;


@Data
public class SavingBankAccountDTO extends BankAccountDTO {
    private String id;
    private double balance;
    private Date createdAt;
    private AccountStatus status;
    private CustomerDTO customerDTO;

    private double interestRate;


}
//lazy charge juste les attrinbuts de compte