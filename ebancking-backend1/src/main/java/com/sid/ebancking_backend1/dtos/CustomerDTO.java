package com.sid.ebancking_backend1.dtos;

import lombok.Data;


@Data //genere getterrs et setttres  tostring ...
public class CustomerDTO {
    private Long id;
    private String name;
    private String email;
}