package com.sid.ebancking_backend1.web;

import com.sid.ebancking_backend1.dtos.CustomerDTO;
import com.sid.ebancking_backend1.entities.Customer;
import com.sid.ebancking_backend1.exceptions.CustomerNotFoundException;
import com.sid.ebancking_backend1.services.BankAccountService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@Slf4j
public class CustomerRestController {
    private BankAccountService bankAccountService;
   @GetMapping("/customers")
    public List<CustomerDTO> customers(){
       return bankAccountService.listCustomer();
   }
    @GetMapping("/customers/{id}")
   public CustomerDTO getCustomer(@PathVariable(name = "id") Long CustomerId) throws CustomerNotFoundException {
       return bankAccountService.getCustomer(CustomerId);


   }
   @PostMapping("/customers")
   public CustomerDTO saveCustomer(@RequestBody CustomerDTO customerDTO){
      return bankAccountService.saveCustomer(customerDTO);
   }
   @PutMapping("/customers/{customerId}")
   public CustomerDTO updateCustomer(@PathVariable Long customerId,@RequestBody CustomerDTO customerDTO){
       customerDTO.setId(customerId);
       return bankAccountService.updateCustomer(customerDTO);

   }
   @DeleteMapping("/customers/{id}")
   public void deleteCustomer(@PathVariable Long id){
       bankAccountService.deleteCustomer(id);
   }

}

