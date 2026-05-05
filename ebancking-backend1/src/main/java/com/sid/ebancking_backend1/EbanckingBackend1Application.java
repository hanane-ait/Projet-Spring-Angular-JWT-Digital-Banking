package com.sid.ebancking_backend1;

import com.sid.ebancking_backend1.dtos.BankAccountDTO;
import com.sid.ebancking_backend1.dtos.CurrentBankAccountDTO;
import com.sid.ebancking_backend1.dtos.CustomerDTO;
import com.sid.ebancking_backend1.dtos.SavingBankAccountDTO;
import com.sid.ebancking_backend1.entities.*;
import com.sid.ebancking_backend1.enums.AccountStatus;
import com.sid.ebancking_backend1.enums.OperationType;
import com.sid.ebancking_backend1.exceptions.BankAccountNotFoundException;
import com.sid.ebancking_backend1.exceptions.CustomerNotFoundException;
import com.sid.ebancking_backend1.exceptions.balanceNotSufficientExceptions;
import com.sid.ebancking_backend1.repositories.AccountOperationRepository;
import com.sid.ebancking_backend1.repositories.BankAccountRepository;
import com.sid.ebancking_backend1.repositories.CustomerRepository;
import com.sid.ebancking_backend1.services.BankAccountService;
import com.sid.ebancking_backend1.services.BankService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.stream.Stream;

@SpringBootApplication
public class EbanckingBackend1Application {

	public static void main(String[] args) {

		SpringApplication.run(EbanckingBackend1Application.class, args);
	}
	@Bean
	CommandLineRunner commandLineRunner(BankAccountService bankAccountService) {
		return args -> {

			// 1. Création des clients
			Stream.of("hassan", "Imane", "Mohammed").forEach(name -> {
				CustomerDTO customer = new CustomerDTO();
				customer.setName(name);
				customer.setEmail(name + "@gmail.com");
				bankAccountService.saveCustomer(customer);
			});

			// 2. Création des comptes
			bankAccountService.listCustomer().forEach(customer -> {
				try {
					bankAccountService.saveCurrentBankAccount(
							Math.random() * 9000,
							9000,
							customer.getId()
					);

					bankAccountService.saveSavingBankAccount(
							Math.random() * 4000,
							5.5,
							customer.getId()
					);

				} catch (CustomerNotFoundException e) {
					e.printStackTrace();
				}
			});

			// 3. Opérations sur comptes
			List<BankAccountDTO> bankAccounts = bankAccountService.bankAccountList();

			for (BankAccountDTO bankAccount : bankAccounts) {

				for (int i = 0; i < 10; i++) {

					String accountId;

					if (bankAccount instanceof SavingBankAccountDTO) {
						accountId = ((SavingBankAccountDTO) bankAccount).getId();
					} else {
						accountId = ((CurrentBankAccountDTO) bankAccount).getId();
					}

					try {
						bankAccountService.credit(
								accountId,
								100 + Math.random() * 500,
								"Credit"
						);

						bankAccountService.debit(
								accountId,
								10000 + Math.random() * 9000,
								"Debit"
						);

					} catch (BankAccountNotFoundException e) {
						System.out.println("Account not found: " + accountId);
					} catch (balanceNotSufficientExceptions e) {
						System.out.println("⚠ Solde insuffisant pour account: " + accountId);
					}
				}
			}
		};
	}

	//@Bean
    CommandLineRunner start(CustomerRepository customerRepository,
                            BankAccountRepository bankAccountRepository,
                            AccountOperationRepository accountOperationRepository){
		return args ->{
			Stream.of("Hassan","Yassine","Aicha").forEach(name->{
				Customer customer = new Customer();
				customer.setName(name);
				customer.setEmail(name+"@gmail.com");
				customerRepository.save(customer);
			});
			customerRepository.findAll().forEach(cust->{
				CurentAcount curentAcount = new CurentAcount();
				curentAcount.setId(UUID.randomUUID().toString());
				curentAcount.setBalance(Math.random()*90000);
				curentAcount.setCreatedAt(new Date());
				curentAcount.setStatus(AccountStatus.CREATED);
				curentAcount.setCustomer(cust);
				curentAcount.setOverDraft(9000);
				bankAccountRepository.save(	curentAcount);

				SavingAccount savingAcount = new SavingAccount();
				savingAcount.setId(UUID.randomUUID().toString());
				savingAcount .setBalance(Math.random()*90000);
				savingAcount .setCreatedAt(new Date());
				savingAcount .setStatus(AccountStatus.CREATED);
				savingAcount .setCustomer(cust);
				savingAcount .setInterestRate(5.5);
				bankAccountRepository.save(	savingAcount );
					}

			);

			bankAccountRepository.findAll().forEach(acc->{
				for(int i = 0; i<10 ; i++){
					AccountOperation accountOperation = new AccountOperation();
					accountOperation.setOperationDate(new Date());
					accountOperation.setAmount(Math.random()*12000);
					accountOperation.setType(Math.random()>0.5? OperationType.DEBIT: OperationType.CREDIT);
					accountOperation.setBankAccount(acc);
					accountOperationRepository.save(accountOperation);
				}



			});
		};

	}

}
