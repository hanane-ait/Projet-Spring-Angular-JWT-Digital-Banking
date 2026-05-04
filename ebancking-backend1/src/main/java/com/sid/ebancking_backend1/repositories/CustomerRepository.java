package com.sid.ebancking_backend1.repositories;

import com.sid.ebancking_backend1.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
