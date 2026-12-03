package org.server.webservice;

import org.dto.CustomerDTO;
import org.server.db.Customer;

public class CustomerService {


    public Customer createCustomer(CustomerDTO toCreate) {
        return Customer.createCustomer(toCreate);
    }


}
