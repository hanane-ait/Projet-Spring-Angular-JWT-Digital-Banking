package com.sid.ebancking_backend1.dtos;

import com.sid.ebancking_backend1.enums.AccountStatus;
import lombok.Data;

import java.util.Date;


@Data
public class CurrentBankAccountDTO extends BankAccountDTO{
    private String id;
    private double balance;
    private Date createdAt;
    private AccountStatus status;
    private CustomerDTO customerDTO;

    private double overDraft;

}
//lazy charge juste les attrinbuts de compte