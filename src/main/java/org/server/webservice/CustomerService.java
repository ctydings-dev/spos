package org.server.webservice;

import org.dto.CustomerDTO;
import org.server.db.Customer;
import org.util.CassGenUtils;

import java.util.ArrayList;
import java.util.List;

public class CustomerService {


    public Customer createCustomer(CustomerDTO toCreate) {
        return Customer.createCustomer(toCreate);
    }


    public List<CustomerDTO> searchCustomers(CustomerDTO toUse) {
        List<CustomerDTO> ret = new ArrayList();


        for (Customer cust : Customer.getCustomers()) {
            boolean add = true;

            if (CassGenUtils.hasValue(toUse.code) == true) {
                add = add & cust.getCode().toUpperCase().contains(toUse.code.toUpperCase().trim());
            }

            if (CassGenUtils.hasValue(toUse.firstName) == true) {
                add = add & cust.getFirstName().toUpperCase().contains(toUse.firstName.toUpperCase().trim());
            }
            if (CassGenUtils.hasValue(toUse.middleName) == true) {
                add = add & cust.getMiddleName().toUpperCase().contains(toUse.middleName.toUpperCase().trim());
            }
            if (CassGenUtils.hasValue(toUse.lastName) == true) {
                add = add & cust.getLastName().toUpperCase().contains(toUse.lastName.toUpperCase().trim());
            }

            if (add == true) {
                ret.add(cust.toDTO());

            }

        }


        return ret;
    }


}
