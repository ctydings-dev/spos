package org.server.webservice;

import org.dto.CustomerDTO;
import org.server.db.Customer;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@Component
@RequestMapping("/api/customers")
public class CustomerController {
    CustomerService customer = new CustomerService();


    @GetMapping("/code")
    public CustomerDTO getCustomerByCode(@RequestParam("code") String code) {
        return Customer.getCustomerByCode(code).toDTO();
    }

    @GetMapping("/all")
    public List<CustomerDTO> getCustomers() {

        List<CustomerDTO> ret = Customer.getCustomerDTOs();
        return ret;
    }

    @PostMapping("/create")
    public ResponseEntity<String> createCustomer(@RequestBody CustomerDTO toCreate) {
        customer.createCustomer(toCreate);
        return ResponseEntity.status(HttpStatus.CREATED).body("Customer Created!");

    }

}
