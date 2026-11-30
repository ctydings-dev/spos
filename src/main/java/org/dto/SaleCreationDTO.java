package org.dto;

import java.util.List;

public class SaleCreationDTO {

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
