package org.server.webservice;

import org.dto.CustomerDTO;
import org.server.db.Customer;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@Component
@RequestMapping("/api/customers")
public class CustomerController {
    CustomerService customer = new CustomerService();
    SaleService sales = new SaleService();


    @GetMapping("/code")
    public CustomerDTO getCustomerByCode(@RequestParam("code") String code) {
        Customer cust = Customer.getCustomerByCode(code);
        CustomerDTO ret = cust.toDTO();
        ret.sales = sales.getSalesForCustomer(ret);
        return ret;
    }

    @GetMapping("/all")
    public List<CustomerDTO> getCustomers() {
        List<CustomerDTO> ret = Customer.getCustomerDTOs();
        return ret;
    }

    @GetMapping("/search")
    public List<CustomerDTO> searchCustomers(CustomerDTO params) {
        List<CustomerDTO> ret = customer.searchCustomers(params);
        return ret;
    }


    @PostMapping("/create")
    public CustomerDTO createCustomer(@RequestBody CustomerDTO toCreate) {
        Customer result = customer.createCustomer(toCreate);
        return result.toDTO();
    }

}
