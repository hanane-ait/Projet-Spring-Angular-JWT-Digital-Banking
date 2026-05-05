package com.sid.ebancking_backend1.services;

import com.sid.ebancking_backend1.dtos.*;
import com.sid.ebancking_backend1.exceptions.BankAccountNotFoundException;
import com.sid.ebancking_backend1.exceptions.CustomerNotFoundException;
import com.sid.ebancking_backend1.exceptions.balanceNotSufficientExceptions;

import java.util.List;

public interface BankAccountService {
    public CustomerDTO saveCustomer(CustomerDTO customerDTO);
    CurrentBankAccountDTO saveCurrentBankAccount(double initialBalance, double overDraft, Long customerId) throws CustomerNotFoundException;
    SavingBankAccountDTO saveSavingBankAccount(double initialBalance, double interestRate, Long customerId) throws CustomerNotFoundException;
    List<CustomerDTO> listCustomer();
    BankAccountDTO getBankAccount(String accountId) throws BankAccountNotFoundException;
    void debit(String accountId,double amount,String description) throws BankAccountNotFoundException, balanceNotSufficientExceptions;
    void credit(String accountId,double amount,String description) throws BankAccountNotFoundException;
    void transfer(String accountIdSource,String accountIdDestination,double amount) throws BankAccountNotFoundException, balanceNotSufficientExceptions;

    List<BankAccountDTO> bankAccountList();

    CustomerDTO getCustomer(Long CustomerId) throws  CustomerNotFoundException;

    CustomerDTO updateCustomer(CustomerDTO customerDTO);

    void deleteCustomer(Long customerId);

    List<AccountOperationDTO> accountHistory(String accountId);


    AccountHistoryDTO getAccountHistory(String accountId, int page, int size) throws BankAccountNotFoundException;
}
