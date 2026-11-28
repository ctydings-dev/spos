package org.server.db;

import jakarta.persistence.*;

@Entity
@Table(name = "inventory_price")
public class InventoryPrice extends DBObject {


    @Id
    @GeneratedValue(strategy =GenerationType.SEQUENCE)

    private Integer id;



    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "inventory")
    private Inventory inventory;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sku_price")
    private SkuPrice sku;



    public InventoryPrice(Inventory inventory, SkuPrice sku) {
        this.inventory = inventory;
        this.sku = sku;

    }


    public InventoryPrice() {
    }


    protected boolean requriesLog(){
        return false;
    }



    public Inventory getInventory() {
        return inventory;
    }

    public void setInventory(Inventory inventory) {
        this.inventory = inventory;
    }

    public String getTableName() {
        return "INVENTORY_PRICE";
    }


}