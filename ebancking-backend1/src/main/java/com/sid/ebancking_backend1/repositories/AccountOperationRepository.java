package com.sid.ebancking_backend1.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.sid.ebancking_backend1.entities.AccountOperation;

import java.util.List;

public interface AccountOperationRepository extends JpaRepository<AccountOperation, Long> {

     List<AccountOperation> findByBankAccountId(String accountId);

     Page<AccountOperation> findByBankAccountId(String accountId, Pageable pageable);
}