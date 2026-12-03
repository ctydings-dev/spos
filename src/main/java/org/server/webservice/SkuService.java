package org.server.webservice;

import org.dto.SkuDTO;
import org.dto.SkuPriceDTO;
import org.server.db.Sku;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public class SkuService {


    public SkuDTO getCustomerByCode(String sku) {

        return Sku.getSku(sku).toDTO();
    }

    public SkuDTO getSkuByKey(String key) {

        return Sku.getSkuByKey(key).toDTO();
    }


    public List<SkuDTO> getSkus() {

        List<SkuDTO> ret = Sku.getSkuDTOs();
        return ret;
    }

    public ResponseEntity<String> createSku(@RequestBody SkuDTO toCreate) {
        Sku created = Sku.createSku(toCreate);
        return ResponseEntity.status(HttpStatus.CREATED).body(created.getId().toString());
    }

    public ResponseEntity<String> createSku(@RequestBody SkuPriceDTO toCreate) {
        //Sku.createSku(toCreate);
        return ResponseEntity.status(HttpStatus.CREATED).body("Sku Created!");
    }

}
