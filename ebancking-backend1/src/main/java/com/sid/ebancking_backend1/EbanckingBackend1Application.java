package com.sid.ebancking_backend1;

import com.sid.ebancking_backend1.entities.*;
import com.sid.ebancking_backend1.enums.AccountStatus;
import com.sid.ebancking_backend1.enums.OperationType;
import com.sid.ebancking_backend1.repositories.AccountOperationRepository;
import com.sid.ebancking_backend1.repositories.BankAccountRepository;
import com.sid.ebancking_backend1.repositories.CustomerRepository;
import com.sid.ebancking_backend1.services.BankService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;
import java.util.UUID;
import java.util.stream.Stream;

@SpringBootApplication
public class EbanckingBackend1Application {

	public static void main(String[] args) {

		SpringApplication.run(EbanckingBackend1Application.class, args);
	}
	@Bean
	CommandLineRunner commandLineRunner(
	                        BankService bankService
	                        ) {
		return args -> {
			bankService.consulter();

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
