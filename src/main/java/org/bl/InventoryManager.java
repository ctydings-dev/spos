package org.bl;

import org.server.db.*;

public class InventoryManager {

    private Inventory inv;

    public InventoryManager(Inventory inv) {

        this.inv = inv;

    }

    public Inventory getInventory() {
        return this.inv;
    }

    public InventoryQty getQty(Sku sku) {

        return InventoryQty.getEntry(this.getInventory(), sku);

    }


    public boolean canPerform(Sku sku, int qty) {
        return (this.getQty(sku).getQty() + qty) >= 0;
    }

    public void createPOItem(SkuPrice skuPrice, int qty) {

        addSkuPrice(skuPrice);
        InventoryAction delivery = new InventoryAction(null, this.getInventory(), InventoryActionType.PURCHASE_ORDER, skuPrice, qty);
        delivery.save();
        addQty(skuPrice.getSku(), qty);
    }


    public void deliverItems(Inventory source, SkuPrice sku, int qty) {

    }

    public InventoryPrice addSkuPrice(SkuPrice toAdd) {
        return InventoryPrice.addSkuPrice(this.getInventory(), toAdd);
    }


    public boolean canPerform(InventoryAction toCheck) {

        return this.getInventory().canPerformTransfer(toCheck.getSku(), toCheck.getQty());

    }

    protected void addQty(Sku sku, int qty) {
        InventoryQty.getEntry(this.getInventory(), sku).addQty(qty);
    }

    protected void removeQty(Sku sku, int qty) {
        InventoryQty.getEntry(this.getInventory(), sku).removeQty(qty);
    }


    public InventoryAction sellItem(InventoryManager dest, SkuPrice skuPrice, int qty, double adj) {

        InventoryAction delivery = new InventoryAction(this.getInventory(), dest.getInventory(), InventoryActionType.SALE, skuPrice, qty, adj);


        if (this.canPerform(delivery) == false) {
            throw new IllegalArgumentException("Insufficent Inventory For Sale!");
        }


        delivery.save();
        removeQty(skuPrice.getSku(), qty);
        dest.addQty(skuPrice.getSku(), qty);

        return delivery;
    }

    public InventoryAction deliverItem(InventoryManager dest, SkuPrice skuPrice, int qty) {


        InventoryAction delivery = new InventoryAction(this.getInventory(), dest.getInventory(), InventoryActionType.SHIPMENT, skuPrice, qty);


        if (this.canPerform(delivery) == false) {
            throw new IllegalArgumentException("Insufficent Inventory For Delivery!");
        }


        delivery.save();
        removeQty(skuPrice.getSku(), qty);
        dest.addQty(skuPrice.getSku(), qty);
        return delivery;
    }
}
