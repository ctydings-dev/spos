package org.server.webservice;

import org.dto.CustomerDTO;
import org.dto.InventoryDTO;
import org.dto.InventoryInformationDTO;
import org.server.db.Customer;
import org.server.db.Inventory;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Component
@RequestMapping("/api/inventories")
public class InventoryController {


    @GetMapping("/key")
    public InventoryDTO getInventoryByKey(String key) {
        return Inventory.getInventoryByKey(key).toDTO();
    }

    @GetMapping("/detail")
    public InventoryInformationDTO getInventoryDetailByKey(InventoryDTO inventory) {
        return Inventory.getInventoryByKey(inventory.key).getInventoryInformation();
    }

    @GetMapping("/customer")
    public InventoryDTO getInventoryDetailByKey(CustomerDTO customer) {
        Customer cust = Customer.getCustomer(customer);
        return Inventory.getInventoryForCustomer(cust).toDTO();
    }

}
