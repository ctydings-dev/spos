package org.dto;

import java.util.List;

public class SaleDTO extends ActiveBaseDTO {

    public SaleDTO(ActiveBaseDTO base) {
        super(base);
    }

    public SaleDTO() {

    }


    public CustomerDTO buyer;

    public String status;

    public String name;

    public String notes;

    public String code;

    public List<SaleItemDTO> items;

    public String time;

    public double cash;

    public boolean isPO;

    public int totalItems;

    public double totalPrice;


}
