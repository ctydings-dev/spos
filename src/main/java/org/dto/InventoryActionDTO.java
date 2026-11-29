package org.dto;

import org.server.db.InventoryActionType;

public class InventoryActionDTO extends BaseDTO {

    public SkuPriceDTO skuPrice;

    public InventoryDTO inventory;

    public InventoryActionType type;

    public Integer qty;

    public InventoryActionDTO() {

    }

    public InventoryActionDTO(BaseDTO base) {
        super(base);
    }

}
