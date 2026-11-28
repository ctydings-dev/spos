package org.server.db;

import jakarta.persistence.*;
import org.dto.InventoryActionDTO;

@Entity
@Table(name = "inventory_action")
public class InventoryAction extends Base {


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sku_price")
    private SkuPrice sku;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "inventory")
    private Inventory inventory;


    @Column(name = "qty")
private Integer qty;

    @Enumerated(EnumType.STRING)
    @Column(name = "action_type" , length = 16)
private InventoryActionType type;

    @Column(name = "time")
    private java.sql.Timestamp sqlTimestamp;





    public InventoryAction(Inventory inventory, SkuPrice sku, InventoryActionType type, Integer value) {
        this.sku = sku;
        this.qty = value;
        this.type = type;
        this.inventory = inventory;
    }

    public String getTableName() {
        return "INVENTORY_ACTION";
    }


    protected Log createLog(String tableName, User user) {
        return  new Log(tableName, user, LogType.INVENTORY, "INVENTORY ACTIION");


    }



    public InventoryActionDTO toDTO(){
        InventoryActionDTO ret = new InventoryActionDTO(this.getBaseDTO());

        ret.inventory = this.getInventory().toDTO();
        ret.skuPrice = this.getSkuPrice().toDTO();

        return ret;

    }


    public SkuPrice getSkuPrice() {
        return sku;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public Integer getQty() {
        return qty;
    }

    public Sku getSku(){
        return this.getSkuPrice().getSku();
    }

    public InventoryActionType getType() {
        return type;
    }
}