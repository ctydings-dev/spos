package org.dto;

public class SkuPriceDTO extends ActiveBaseDTO {

    public SkuDTO sku;

    public double price;

    public String description;

    public SkuPriceDTO(ActiveBaseDTO base) {
        super(base);
    }

    public SkuPriceDTO() {

    }

}
