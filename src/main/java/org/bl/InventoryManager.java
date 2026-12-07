package org.bl;

import org.dto.PurchaseOrderCreationDTO;
import org.dto.PurchaseOrderCreationLineItemDTO;
import org.server.db.*;

import java.util.ArrayList;
import java.util.List;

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


    public static Sale createPurchaseOrder(PurchaseOrderCreationDTO data) {

        InventoryManager mng = new InventoryManager(Inventory.getInventory(data.source));
        return mng.createPO(data);
    }


    public Sale createPO(PurchaseOrderCreationDTO data) {
        Inventory destInv = Inventory.getInventoryByKey(data.destination.key);
        Customer buyer = destInv.getCustomer();
        Customer seller = Inventory.getInventoryByKey(data.source.key).getCustomer();

        Sale poSale = new Sale(buyer, seller, data.code, data.name, data.description);
        poSale.setType(SaleStatusType.OPEN);
        List<InventoryAction> actions = new ArrayList();
        for (PurchaseOrderCreationLineItemDTO item : data.items) {
            SkuPrice skuPrice = SkuPrice.getSkuPrice(item.skuPrice);
            InventoryAction act = createPOItem(skuPrice, item.qty, item.adjustment);
            SaleItem si = new SaleItem(poSale, act, SaleManager.PO_IS_PRICE);
            si.save();
        }
        return poSale;
    }

    public InventoryAction createPOItem(SkuPrice skuPrice, int qty, double adj) {

        addSkuPrice(skuPrice);
        InventoryAction delivery = new InventoryAction(null, this.getInventory(), InventoryActionType.PURCHASE_ORDER, skuPrice, qty, adj);
        delivery.save();
        addQty(skuPrice.getSku(), qty);
        return delivery;
    }


    public InventoryAction createPOItem(SkuPrice skuPrice, int qty) {

        addSkuPrice(skuPrice);
        InventoryAction delivery = new InventoryAction(null, this.getInventory(), InventoryActionType.PURCHASE_ORDER, skuPrice, qty);
        delivery.save();
        addQty(skuPrice.getSku(), qty);
        return delivery;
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

            Logger.addLog(delivery.getTableName(), LogType.INVENTORY, "INVNTRY TRNSFR DECLINED - INVALID QTY");

            throw new IllegalArgumentException("Insufficent Inventory For Sale!");
        }


        delivery.save();
        removeQty(skuPrice.getSku(), qty);
        dest.addQty(skuPrice.getSku(), qty);

        return delivery;
    }

    public InventoryAction deliverItem(InventoryManager dest, SkuPrice skuPrice, int qty) {
        return deliverItem(dest, skuPrice, qty, 0);
    }


    public InventoryAction deliverItem(InventoryManager dest, SkuPrice skuPrice, int qty, double adj) {


        InventoryAction delivery = new InventoryAction(this.getInventory(), dest.getInventory(), InventoryActionType.SHIPMENT, skuPrice, qty, adj);


        if (this.canPerform(delivery) == false) {
            Logger.addLog(delivery.getTableName(), LogType.INVENTORY, "INVNTRY TRNSFR DECLINED - INVALID QTY");
            throw new IllegalArgumentException("Insufficent Inventory For Delivery!");
        }


        delivery.save();
        removeQty(skuPrice.getSku(), qty);
        dest.addQty(skuPrice.getSku(), qty);
        return delivery;
    }
}
