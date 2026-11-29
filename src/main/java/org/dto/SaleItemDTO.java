package org.dto;

public class SaleItemDTO extends BaseDTO {

    public SaleItemDTO(BaseDTO base) {
        super(base);
    }
    
    public SaleItemDTO() {

    }


    public InventoryActionDTO invAction;
    public double adjustment;

    public String saleKey;

}
