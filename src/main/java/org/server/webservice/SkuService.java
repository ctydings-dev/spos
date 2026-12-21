package org.server.webservice;

import org.dto.CustomerDTO;
import org.dto.SkuDTO;
import org.dto.SkuPriceDTO;
import org.dto.SkuSearchDTO;
import org.server.db.Inventory;
import org.server.db.InventoryPrice;
import org.server.db.Sku;
import org.server.db.SkuPrice;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.util.CassGenUtils;

import java.util.ArrayList;
import java.util.List;

public class SkuService {


    public SkuDTO getSkuByCode(String sku) {

        return Sku.getSku(sku).toDTO();
    }

    public SkuDTO getSkuByKey(String key) {

        return Sku.getSkuByKey(key).toDTO();
    }


    public List<SkuDTO> getSkus() {

        List<SkuDTO> ret = Sku.getSkuDTOs();
        return ret;
    }

    public List<SkuDTO> searchSku(SkuSearchDTO dto) {

        List<SkuDTO> found = this.getSkus();

        List<SkuDTO> ret = new ArrayList<>();
        for (SkuDTO sku : found) {
            boolean add = true;
            if (CassGenUtils.hasValue(dto.sku) == true) {
                add &= sku.sku.toUpperCase().contains(dto.sku.trim().toUpperCase());
            }
            if (add == true) {
                ret.add(sku);
            }
        }
        return ret;
    }


    public List<SkuPriceDTO> getPrices(String code, CustomerDTO owner) {
        Sku sku = Sku.getSku(code);
        List<SkuPriceDTO> ret = new ArrayList();
        Inventory inv = Inventory.getInventoryForCustomer(owner.key);
        for (SkuPrice price : InventoryPrice.getSkuPrices(inv, sku)) {
            ret.add(price.toDTO());
        }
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
