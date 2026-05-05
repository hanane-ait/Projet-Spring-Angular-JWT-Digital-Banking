package com.sid.ebancking_backend1.services;

import com.sid.ebancking_backend1.dtos.*;
import com.sid.ebancking_backend1.entities.*;
import com.sid.ebancking_backend1.enums.OperationType;
import com.sid.ebancking_backend1.exceptions.BankAccountNotFoundException;
import com.sid.ebancking_backend1.exceptions.CustomerNotFoundException;
import com.sid.ebancking_backend1.exceptions.balanceNotSufficientExceptions;
import com.sid.ebancking_backend1.mappers.BankAccountMapperImpl;
import com.sid.ebancking_backend1.repositories.AccountOperationRepository;
import com.sid.ebancking_backend1.repositories.BankAccountRepository;
import com.sid.ebancking_backend1.repositories.CustomerRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
@AllArgsConstructor
@Slf4j
public class BankAccountServiceImpl implements BankAccountService{
    private CustomerRepository customerRepository;
    private BankAccountRepository bankAccountRepository;
    private AccountOperationRepository accountOperationRepository;

    private BankAccountMapperImpl dtoMapper;

    @Override
    public CustomerDTO saveCustomer(CustomerDTO customerDTO) {
        log.info("Saving new Customer");
        Customer customer=dtoMapper.fromCustomerDTO(customerDTO);
        Customer savedCustomer = customerRepository.save(customer);
        return dtoMapper.fromCustomer(savedCustomer);
    }

    @Override
    public CurrentBankAccountDTO saveCurrentBankAccount(double initialBalance, double overDraft, Long customerId) throws CustomerNotFoundException {
        Customer customer=customerRepository.findById(customerId).orElse(null);
        if(customer==null)
            throw new CustomerNotFoundException("Customer not found");
        CurentAcount curentAcount = new CurentAcount();
        curentAcount.setId(UUID.randomUUID().toString());
        curentAcount.setCreatedAt(new Date());
        curentAcount.setBalance(initialBalance);
        curentAcount.setOverDraft(overDraft);
        curentAcount.setCustomer(customer);
        CurentAcount savedBankAcount = bankAccountRepository.save(curentAcount);
        return  dtoMapper.fromCurrentBankAccount(savedBankAcount);
    }

    @Override
    public SavingBankAccountDTO saveSavingBankAccount(double initialBalance, double interestRate, Long customerId) throws CustomerNotFoundException {
        Customer customer=customerRepository.findById(customerId).orElse(null);
        if(customer==null)
            throw new CustomerNotFoundException("Customer not found");
        SavingAccount savingAccount = new SavingAccount();
        savingAccount.setId(UUID.randomUUID().toString());
        savingAccount.setCreatedAt(new Date());
        savingAccount.setBalance(initialBalance);
        savingAccount.setInterestRate(interestRate);
        savingAccount.setCustomer(customer);
        SavingAccount savedBankAcount = bankAccountRepository.save(savingAccount);
        return  dtoMapper.fromSavingBankAccount(savedBankAcount);
    }


    @Override
    public List<CustomerDTO> listCustomer() {

        List<Customer> customers = customerRepository.findAll();
        List<CustomerDTO> customersDTOS =customers.stream()
                .map(cust->dtoMapper.fromCustomer(cust))
                .collect(Collectors.toList());
        return customersDTOS;
    }

    @Override
    public BankAccountDTO getBankAccount(String accountId) throws BankAccountNotFoundException {
        BankAccount bankAccount = bankAccountRepository.findById(accountId)
                .orElseThrow(()->new BankAccountNotFoundException("BankAccoubt not found"));
        if(bankAccount instanceof  SavingAccount) {
            SavingAccount savingAccount = (SavingAccount) bankAccount;
            return dtoMapper.fromSavingBankAccount(savingAccount);
        }else{
            CurentAcount curentAcount = (CurentAcount) bankAccount;
            return dtoMapper.fromCurrentBankAccount(curentAcount);
        }

    }

    @Override
    public void debit(String accountId, double amount, String description) throws BankAccountNotFoundException, balanceNotSufficientExceptions {
        BankAccount bankAccount = bankAccountRepository.findById(accountId)
                .orElseThrow(()->new BankAccountNotFoundException("BankAccoubt not found"));
        if( bankAccount.getBalance()< amount)
            throw new balanceNotSufficientExceptions("Balance not sufficient");
        AccountOperation accountOperation = new AccountOperation();
        accountOperation.setType(OperationType.DEBIT);
        accountOperation.setAmount(amount);
        accountOperation.setDescription(description);
        accountOperation.setOperationDate(new Date());
        accountOperation.setBankAccount(bankAccount);
       accountOperationRepository.save(accountOperation);
       bankAccount.setBalance(bankAccount.getBalance()-amount);
       bankAccountRepository.save(bankAccount);
    }

    @Override
    public void credit(String accountId, double amount, String description) throws BankAccountNotFoundException{
        BankAccount bankAccount = bankAccountRepository.findById(accountId)
                .orElseThrow(()->new BankAccountNotFoundException("BankAccoubt not found"));
        AccountOperation accountOperation = new AccountOperation();
        accountOperation.setType(OperationType.CREDIT);
        accountOperation.setAmount(amount);
        accountOperation.setDescription(description);
        accountOperation.setOperationDate(new Date());
        accountOperation.setBankAccount(bankAccount);
        accountOperationRepository.save(accountOperation);
        bankAccount.setBalance(bankAccount.getBalance()+amount);
        bankAccountRepository.save(bankAccount);

    }

    @Override
    public void transfer(String accountIdSource, String accountIdDestination, double amount) throws BankAccountNotFoundException, balanceNotSufficientExceptions{
        debit(accountIdSource,amount,"transfert to "+ accountIdDestination);
        credit(accountIdSource,amount,"transfert from " + accountIdSource);

    }
    @Override
    public List<BankAccountDTO> bankAccountList(){
        List<BankAccount> bankAccounts = bankAccountRepository.findAll();
        List<BankAccountDTO> bankAccountDTOS=bankAccounts.stream().map(bankAccount -> {
            if(bankAccount instanceof SavingAccount){
                SavingAccount savingAccount = (SavingAccount) bankAccount;
                return dtoMapper.fromSavingBankAccount(savingAccount);
            }
            else{
                CurentAcount curentAcount = (CurentAcount) bankAccount;
                return dtoMapper.fromCurrentBankAccount(curentAcount);
            }
        }).collect(Collectors.toList());
        return bankAccountDTOS;
    }
    @Override
    public CustomerDTO getCustomer(Long CustomerId) throws  CustomerNotFoundException {
         Customer customer = customerRepository.findById(CustomerId)
             .orElseThrow(()->new CustomerNotFoundException("Customer Not found "));
         return dtoMapper.fromCustomer(customer);
    }

    @Override
    public CustomerDTO updateCustomer(CustomerDTO customerDTO) {
        log.info("Saving new Customer");
        Customer customer=dtoMapper.fromCustomerDTO(customerDTO);
        Customer savedCustomer = customerRepository.save(customer);
        return dtoMapper.fromCustomer(savedCustomer);
    }
    @Override
    public void deleteCustomer(Long customerId){
        customerRepository.deleteById(customerId);
    }

   @Override
   public List<AccountOperationDTO> accountHistory(String accountId){
        List<AccountOperation>accountOperations=accountOperationRepository.findByBankAccountId(accountId);
        return accountOperations.stream()
                .map(op-> dtoMapper.fromAccountOperation(op))
                .collect(Collectors.toList());
        }

    @Override
    public AccountHistoryDTO getAccountHistory(String accountId, int page, int size) throws BankAccountNotFoundException {

        BankAccount bankAccount = bankAccountRepository.findById(accountId)
                .orElseThrow(() -> new BankAccountNotFoundException("Account not Found"));

        Page<AccountOperation> accountOperations =
                accountOperationRepository.findByBankAccountId(accountId, PageRequest.of(page, size));

        AccountHistoryDTO accountHistoryDTO = new AccountHistoryDTO();

        List<AccountOperationDTO> accountOperationDTOS =
                accountOperations.getContent()
                        .stream()
                        .map(op -> dtoMapper.fromAccountOperation(op))
                        .collect(Collectors.toList());

        accountHistoryDTO.setAccountOperationDTOS(accountOperationDTOS);
        accountHistoryDTO.setAccountId(bankAccount.getId());
        accountHistoryDTO.setBalance(bankAccount.getBalance());
        accountHistoryDTO.setCurrentPage(page);
        accountHistoryDTO.setTotalPages(accountOperations.getTotalPages());

        return accountHistoryDTO;
    }
}
