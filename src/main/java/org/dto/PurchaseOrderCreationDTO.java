package org.dto;

import java.util.List;

public class PurchaseOrderCreationDTO {

    public InventoryDTO source;

    public InventoryDTO destination;

    public String name;

    public String code;

    public String description;

    public List<PurchaseOrderCreationLineItemDTO> items;

}
