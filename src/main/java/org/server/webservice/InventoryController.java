package org.server.webservice;

import org.dto.CustomerDTO;
import org.dto.InventoryDTO;
import org.dto.InventoryInformationDTO;
import org.server.db.Inventory;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Component
@RequestMapping("/api/inventories")
public class InventoryController {
    private InventoryService service;

    @GetMapping("/key")
    public InventoryDTO getInventoryByKey(String key) {
        return Inventory.getInventoryByKey(key).toDTO();
    }

    @GetMapping("/detail")
    public InventoryInformationDTO getInventoryDetailByKey(InventoryDTO inventory) {
        return service.getInventoryDetailByKey(inventory);
    }

    @GetMapping("/customer")
    public InventoryDTO getInventoryDetailByKey(CustomerDTO customer) {
        return service.getInventoryDetailByKey(customer);
    }

}
