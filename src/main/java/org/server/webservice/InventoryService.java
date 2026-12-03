package org.server.webservice;

import org.dto.CustomerDTO;
import org.dto.InventoryDTO;
import org.dto.InventoryInformationDTO;
import org.server.db.Customer;
import org.server.db.Inventory;

public class InventoryService {


    public InventoryDTO getInventoryByKey(String key) {
        return Inventory.getInventoryByKey(key).toDTO();
    }


    public InventoryInformationDTO getInventoryDetailByKey(InventoryDTO inventory) {
        return Inventory.getInventoryByKey(inventory.key).getInventoryInformation();
    }


    public InventoryDTO getInventoryDetailByKey(CustomerDTO customer) {
        Customer cust = Customer.getCustomer(customer);
        return Inventory.getInventoryForCustomer(cust).toDTO();
    }


}
