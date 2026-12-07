package org.server.webservice;

import org.dto.CustomerDTO;
import org.server.db.Customer;

import java.util.ArrayList;
import java.util.List;

public class CustomerService {


    public Customer createCustomer(CustomerDTO toCreate) {
        return Customer.createCustomer(toCreate);
    }


    public List<Customer> searchCustomers(CustomerDTO toUse) {
        List<Customer> ret = new ArrayList();


        for (Customer cust : Customer.getCustomers()) {
            boolean add = true;


            if (add == true) {
                ret.add(cust);
                ret.add(cust);
            }

        }


        return ret;
    }


}
