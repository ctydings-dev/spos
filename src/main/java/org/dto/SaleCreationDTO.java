package org.dto;

import java.util.ArrayList;
import java.util.List;

public class SaleCreationDTO {
    public SaleCreationDTO() {
        this.items = new ArrayList<>();
        this.payments = new ArrayList<>();
    }

    public String name;

    public String code;

    public InventoryDTO seller;

    public InventoryDTO buyer;

    public String description;

    public List<SaleCreationLineItemDTO> items;

    public List<SaleCreationPaymentLineDTO> payments;

    public double cash;

    public boolean addToCredit;


}
