package com.sid.ebancking_backend1.mappers;

import com.sid.ebancking_backend1.dtos.AccountOperationDTO;
import com.sid.ebancking_backend1.dtos.CurrentBankAccountDTO;
import com.sid.ebancking_backend1.dtos.CustomerDTO;
import com.sid.ebancking_backend1.dtos.SavingBankAccountDTO;
import com.sid.ebancking_backend1.entities.AccountOperation;
import com.sid.ebancking_backend1.entities.CurentAcount;
import com.sid.ebancking_backend1.entities.Customer;
import com.sid.ebancking_backend1.entities.SavingAccount;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

@Service
public class BankAccountMapperImpl {
    public CustomerDTO  fromCustomer(Customer customer){
        CustomerDTO customerDTO = new CustomerDTO();
        BeanUtils.copyProperties(customer,customerDTO);
        //customerDTO.setId(customer.getId());
        //customerDTO.setName(customer.getName());
        //customerDTO.setEmail(customer.getEmail());
        return customerDTO;
    }

    public Customer fromCustomerDTO(CustomerDTO customerDTO){
        Customer customer= new Customer();
        BeanUtils.copyProperties(customerDTO,customer);
        return  customer;
    }

    public SavingBankAccountDTO fromSavingBankAccount(SavingAccount savingAccount){
        SavingBankAccountDTO savingBankAccountDTO = new SavingBankAccountDTO();
        BeanUtils.copyProperties(savingAccount,savingBankAccountDTO);
        savingBankAccountDTO.setCustomerDTO(fromCustomer(savingAccount.getCustomer()));
        savingBankAccountDTO.setType(savingAccount.getClass().getSimpleName());
        return savingBankAccountDTO;

    }

    public SavingAccount fromSavingBankAccountDTO(SavingBankAccountDTO savingBankAccountDTO){
        SavingAccount savingAccount = new SavingAccount();
        BeanUtils.copyProperties(savingBankAccountDTO,savingAccount);
        savingAccount.setCustomer(fromCustomerDTO(savingBankAccountDTO.getCustomerDTO()));
        return savingAccount;

    }


    public CurrentBankAccountDTO fromCurrentBankAccount(CurentAcount currentAccount){
        CurrentBankAccountDTO currentBankAccountDTO = new CurrentBankAccountDTO();
        BeanUtils.copyProperties(currentAccount,currentBankAccountDTO);
        currentBankAccountDTO.setCustomerDTO(fromCustomer(currentAccount.getCustomer()));
        currentBankAccountDTO.setType(currentAccount.getClass().getSimpleName());
        return  currentBankAccountDTO;

    }

    public CurentAcount fromCurrentBankAccountDTO(CurrentBankAccountDTO currentBankAccountDTO){
        CurentAcount curentAcount =  new CurentAcount();
        BeanUtils.copyProperties(currentBankAccountDTO,curentAcount);
        curentAcount.setCustomer(fromCustomerDTO(currentBankAccountDTO.getCustomerDTO()));
        return  curentAcount;
    }

    public AccountOperationDTO fromAccountOperation(AccountOperation accountOperation){
        AccountOperationDTO accountOperationDTO = new AccountOperationDTO();
        BeanUtils.copyProperties(accountOperation,accountOperationDTO);
        return accountOperationDTO;
    }
}

