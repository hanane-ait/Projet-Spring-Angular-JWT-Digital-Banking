package com.sid.ebancking_backend1.services;

import com.sid.ebancking_backend1.entities.BankAccount;
import com.sid.ebancking_backend1.entities.CurentAcount;
import com.sid.ebancking_backend1.entities.SavingAccount;
import com.sid.ebancking_backend1.repositories.BankAccountRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class BankService {
    @Autowired
    private BankAccountRepository bankAccountRepository;
    public void consulter(){
        BankAccount bankAccount= bankAccountRepository.findById("04072ed2-2bf3-43a8-9750-fd0e82c524e9").orElse(null);
        if(bankAccount!=null) {
            System.out.println("*******************");
            System.out.println(bankAccount.getId());
            System.out.println(bankAccount.getBalance());
            System.out.println(bankAccount.getStatus());
            System.out.println(bankAccount.getCreatedAt());
            System.out.println(bankAccount.getCustomer().getName());
            System.out.println(bankAccount.getClass().getSimpleName());
            if (bankAccount instanceof CurentAcount) {
                System.out.println("OverDraft=>" + ((CurentAcount) bankAccount).getOverDraft());

            } else {
                System.out.println("InterestRate=>" + ((SavingAccount) bankAccount).getInterestRate());
            }
            bankAccount.getAccountOperation().forEach(op -> {
                        System.out.println("==========");
                        System.out.println(op.getType());
                        System.out.println(op.getAmount());
                        System.out.println(op.getOperationDate());
                    }

            );
        }
    }
}
