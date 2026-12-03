package org.server.webservice;

import org.dto.SkuDTO;
import org.dto.SkuPriceDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Component
@RequestMapping("/api/skus")
public class SkuController {

    private SkuService service;


    @GetMapping("/sku")
    public SkuDTO getCustomerByCode(String sku) {

        return service.getCustomerByCode(sku);
    }

    @GetMapping("/key")
    public SkuDTO getSkuByKey(String key) {

        return service.getSkuByKey(key);
    }

    @GetMapping("/all")
    public List<SkuDTO> getSkus() {

        return service.getSkus();
    }

    @PostMapping("/create")
    public ResponseEntity<String> createSku(@RequestBody SkuDTO toCreate) {
        return service.createSku(toCreate);
    }


    @PostMapping("/skuprice/create")
    public ResponseEntity<String> createSku(@RequestBody SkuPriceDTO toCreate) {
        return service.createSku(toCreate);
    }


}
