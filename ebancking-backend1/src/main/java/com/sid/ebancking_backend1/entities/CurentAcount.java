package com.sid.ebancking_backend1.entities;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Entity
@DiscriminatorValue("CA")
@Data
@NoArgsConstructor @AllArgsConstructor
public class CurentAcount extends BankAccount {
    private double overDraft;
}
