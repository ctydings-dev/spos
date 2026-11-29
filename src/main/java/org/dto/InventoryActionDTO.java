package org.dto;

import org.server.db.InventoryActionType;

public class InventoryActionDTO extends BaseDTO {

    public SkuPriceDTO skuPrice;

    public InventoryDTO source;

    public InventoryDTO destination;

    public InventoryActionType type;

    public Integer qty;

    public String time;

    public InventoryActionDTO() {

    }

    public InventoryActionDTO(BaseDTO base) {
        super(base);
    }

}
