package org.server.webservice;

import org.dto.CustomerDTO;
import org.dto.SaleDTO;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@Component
@RequestMapping("/api/sales")
public class SaleController {
    SaleService salesService = new SaleService();

    @GetMapping("/code")
    public SaleDTO getSaleByCode(@RequestParam("code") String code) {
        return salesService.getSaleByCode(code);
    }


    @GetMapping("/customer")
    public List<SaleDTO> getSaleForCustomer(CustomerDTO cust) {
        return salesService.getSalesForCustomer(cust);
    }


}
