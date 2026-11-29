package org.dto;

import java.util.List;

public class SaleCreationDTO {

    public String name;

    public String code;

    public InventoryDTO seller;

    public InventoryDTO buyer;

    public CustomerDTO buyingCustomer;

    public List<SaleCreationLineItemDTO> items;

    public List<SaleCreationLineItemDTO> payments;

    public double cash;


}
