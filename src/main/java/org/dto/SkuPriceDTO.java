package org.dto;

public class SkuPriceDTO extends ActiveBaseDTO {

    public SkuDTO sku;

    public double price;

    public SkuPriceDTO(ActiveBaseDTO base) {
        super(base);
    }

    public SkuPriceDTO() {

    }

}
