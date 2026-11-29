package org.dto;

public class InventoryDTO extends BaseDTO {

    public String name;

    public String description;

    public CustomerDTO customer;

    public boolean isMfg;

    public InventoryDTO() {

    }

    public InventoryDTO(BaseDTO base) {
        super(base);
    }

}
