package org.server.webservice;

import org.dto.CustomerDTO;
import org.dto.SaleDTO;
import org.server.db.Customer;
import org.server.db.Sale;

import java.util.ArrayList;
import java.util.List;

public class SaleService {


    public SaleDTO getSaleByCode(String code) {

        Sale sale = Sale.getSaleByCode(code);
        return sale.toDTO();
    }


    public List<SaleDTO> getSalesForCustomer(CustomerDTO cust) {
        List<SaleDTO> ret = new ArrayList();
        List<Sale> sales = Sale.getSalesForCustomer(Customer.getCustomer(cust));


        for (Sale sale : sales) {
            ret.add(sale.toDTO());
        }


        return ret;
    }
}
