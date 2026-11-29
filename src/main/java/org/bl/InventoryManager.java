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

    public void updateInventory(InventoryAction action) {

        this.getQty(action.getSkuPrice().getSku()).updateInventory(action);

    }

    public void addInventoryAction(SkuPrice sku, int qty, InventoryActionType type) {

        if (this.canPerform(sku.getSku(), type.convertQty(qty)) == false) {
            throw new IllegalArgumentException("INSUFFICENT INVENTORY FOR TRANSFER");
        }
        InventoryAction addition = new InventoryAction(this.getInventory(), sku, type, qty);
        addition.save();
        updateInventory(addition);
    }

    public boolean canPerform(Sku sku, int qty) {
        return (this.getQty(sku).getQty() + qty) >= 0;
    }

    public void createPOItem(SkuPrice sku, int qty) {
        this.addInventoryAction(sku, qty, InventoryActionType.PURCHASE_ORDER);
    }

    public void shipOutItem(SkuPrice sku, int qty) {
        this.addInventoryAction(sku, qty, InventoryActionType.SHIPMENT_OUT);
    }

    public void shipInItem(SkuPrice sku, int qty) {
        this.addInventoryAction(sku, qty, InventoryActionType.SHIPMENT_IN);
    }

    public void saleInItem(SkuPrice sku, int qty) {
        this.addInventoryAction(sku, qty, InventoryActionType.SALE_IN);
    }

    public void saleOutItem(SkuPrice sku, int qty) {
        this.addInventoryAction(sku, qty, InventoryActionType.SALE_OUT);
    }

    public void sellTo(InventoryManager buyer, SkuPrice sku, int qty) {
        this.saleOutItem(sku, qty);
        buyer.saleInItem(sku, qty);
    }

    public void buyFrom(InventoryManager seller, SkuPrice sku, int qty) {
        seller.saleOutItem(sku, qty);
        this.saleInItem(sku, qty);
    }

    public void deliverItem(InventoryManager sender, SkuPrice sku, int qty) {
        sender.shipOutItem(sku, qty);
        this.shipInItem(sku, qty);
    }

    public void deliverItems(Inventory source, SkuPrice sku, int qty) {

    }

    public InventoryPrice addSkuPrice(SkuPrice toAdd) {
        InventoryPrice ip = new InventoryPrice(this.getInventory(), toAdd);
        ip.save();
        return ip;
    }

}
