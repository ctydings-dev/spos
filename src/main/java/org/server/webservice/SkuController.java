package org.server.webservice;

import org.dto.CustomerDTO;
import org.dto.SkuDTO;
import org.dto.SkuPriceDTO;
import org.dto.SkuSearchDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Component
@RequestMapping("/api/skus")
public class SkuController {

    private SkuService service = new SkuService();


    @GetMapping("/sku")
    public SkuDTO getCustomerByCode(String sku) {

        return service.getSkuByCode(sku);
    }

    @GetMapping("/key")
    public SkuDTO getSkuByKey(String key) {

        return service.getSkuByKey(key);
    }

    @GetMapping("/all")
    public List<SkuDTO> getSkus() {
        return service.getSkus();
    }

    @GetMapping("/search")
    public List<SkuDTO> searchSkus(SkuSearchDTO params) {
        return service.searchSku(params);
    }


    @GetMapping("/info")
    public List<SkuPriceDTO> getPrices(String sku, CustomerDTO owner) {
        return service.getPrices(sku, owner);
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
