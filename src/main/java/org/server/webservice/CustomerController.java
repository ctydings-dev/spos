package org.server.webservice;

import org.dto.CustomerDTO;
import org.server.db.Customer;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;


@RestController
@Component
@RequestMapping("/api/customers")
public class CustomerController {



    @GetMapping("/code")
    public CustomerDTO getCustomerByCode(String code) {
  return Customer.getCustomerByCode(code).toDTO();
    }

    @GetMapping("/all")
    public List<CustomerDTO> getCustomers(){


        List<CustomerDTO> ret = Customer.getCustomerDTOs();
        return ret;
    }



    @PostMapping("/create")
    public ResponseEntity<String> createCustomer(@RequestBody CustomerDTO toCreate) {
        Customer.createCustomer(toCreate);
        return ResponseEntity.status(HttpStatus.CREATED).body("Customer Created!");
    }




}
