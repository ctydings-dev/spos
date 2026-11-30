package org.server.webservice;

import org.dto.SkuDTO;
import org.dto.SkuPriceDTO;
import org.server.db.Sku;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Component
@RequestMapping("/api/skus")
public class SkuController {

    @GetMapping("/sku")
    public SkuDTO getCustomerByCode(String sku) {

        return Sku.getSku(sku).toDTO();
    }

    @GetMapping("/key")
    public SkuDTO getSkuByKey(String key) {

        return Sku.getSkuByKey(key).toDTO();
    }

    @GetMapping("/all")
    public List<SkuDTO> getSkus() {

        List<SkuDTO> ret = Sku.getSkuDTOs();
        return ret;
    }

    @PostMapping("/create")
    public ResponseEntity<String> createSku(@RequestBody SkuDTO toCreate) {
        Sku created = Sku.createSku(toCreate);
        return ResponseEntity.status(HttpStatus.CREATED).body(created.getId().toString());
    }


    @PostMapping("/skuprice/create")
    public ResponseEntity<String> createSku(@RequestBody SkuPriceDTO toCreate) {
        //Sku.createSku(toCreate);
        return ResponseEntity.status(HttpStatus.CREATED).body("Sku Created!");
    }


}
