package com.sid.ebancking_backend1.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Entity
@Data //genere getterrs et setttres  tostring ...
@NoArgsConstructor
@AllArgsConstructor
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;
    @OneToMany(mappedBy = "customer") //dit a BankAccount q u a avec customer meme relation -\.biderectionelle->donc va avoir meme cle etrangeres
    private List<BankAccount> bankAccounts;
}