package com.sid.ebancking_backend1.repositories;

import com.sid.ebancking_backend1.entities.AccountOperation;
import com.sid.ebancking_backend1.entities.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountOperationRepository extends JpaRepository<AccountOperation,Long> {
}
