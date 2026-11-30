package org.bl;

import org.dto.*;
import org.server.db.*;

import java.util.ArrayList;
import java.util.List;

public class SaleManager {

    private SaleCreationDTO data;

    private Inventory sellerInv, buyerInv;

    private InventoryManager sellerMgr, buyerMgr;


    public SaleManager(SaleCreationDTO source) {
        this.data = source;
    }

    public SaleCreationDTO getData() {
        return this.data;
    }

    public Sale processSale() {
      /*  if (this.balances() == false) {
            throw new IllegalArgumentException("Payments do not equal sale total!");
        }

        if (this.checkQties() == false) {
            throw new IllegalArgumentException("Insufficent inventory for sale!");
        }*/
        return this.createSale();
    }


    public boolean checkQties() {
        InventoryManager invMngr = this.getSellerInventoryManager();


        for (SaleCreationLineItemDTO item : this.getData().items) {
            if (this.checkQty(item, invMngr) == false) {
                return false;
            }
        }


        return true;
    }


    public boolean postSaleCheck(InventoryInformationDTO baseSource, InventoryInformationDTO baseBuyer, SaleCreationDTO sale) {

        for (SaleCreationLineItemDTO item : sale.items) {
            adjustInvForCheck(baseSource, item, false);
            adjustInvForCheck(baseBuyer, item, true);
        }
        return true;
    }


    private boolean checkExpected(InventoryInformationDTO info, boolean isBuyer) {
        InventoryInformationDTO actual = this.getBuyerInventory().getInventoryInformation();


        if (isBuyer == false) {
            actual = this.getSellerInventory().getInventoryInformation();
        }
        if (info.stock.size() != actual.stock.size()) {
            return false;
        }
        for (InventoryQtyDTO item : info.stock) {
            if (checkQty(actual, item) == false) {
                return false;
            }
        }


        return true;

    }

    private static boolean checkQty(InventoryInformationDTO actual, InventoryQtyDTO target) {


        for (InventoryQtyDTO item : actual.stock) {

            if (target.sku.key.equals(item.sku.key) == true) {
                return target.qty == item.qty;
            }


        }


        return false;
    }


    private static void adjustInvForCheck(InventoryInformationDTO inven, SaleCreationLineItemDTO item, boolean isBuyer) {
        if (isBuyer == false) {
            item.qty *= -1;
        }
        for (InventoryQtyDTO entry : inven.stock) {
            if (entry.sku.key.equals(item.skuPrice.sku.key)) {
                entry.qty += item.qty;
                return;
            }
        }
        InventoryQtyDTO toAdd = new InventoryQtyDTO();
        toAdd.sku = item.skuPrice.sku;
        toAdd.qty = item.qty;
        inven.stock.add(toAdd);
    }


    protected Sale createSale() {
        InventoryInformationDTO baseSource = this.getSellerInventory().getInventoryInformation();
        InventoryInformationDTO baseBuyer = this.getBuyerInventory().getInventoryInformation();

        Sale sale = new Sale(this.getData().code, this.getData().name, this.getData().description);
        sale.setCash(this.getData().cash);
        sale.save();
        createInventoryTransactions(sale);

        if (postSaleCheck(baseSource, baseBuyer, this.getData()) == false) {

            User errorUser = new User("WATCHDOG USER");
            Log errorLog = new Log(sale.getTableName(), errorUser, LogType.CRITIAL_ERROR, "Sale Inventory Mismatch");


            throw new IllegalStateException("CRITIAL ERROR! Sale Inventory Mismatch!");

        }


        return sale;
    }


    private List<SaleItem> createInventoryTransactions(Sale sale) {
        List<SaleItem> ret = new ArrayList<>();
        for (SaleCreationLineItemDTO item : this.getData().items) {
            ret.add(sellItem(sale, item));
        }
        return ret;
    }


    protected SaleItem sellItem(Sale sale, SaleCreationLineItemDTO item) {
        InventoryManager sellerInv = this.getSellerInventoryManager();
        InventoryManager buyerInv = this.getBuyerInventoryManager();
        SkuPrice skuPrice = SkuPrice.getSkuPrice(item.skuPrice);
        InventoryAction ivAct = sellerInv.sellItem(buyerInv, skuPrice, item.qty, item.adjustment);
        SaleItem saleItem = new SaleItem(sale, ivAct);
        saleItem.save();
        return saleItem;
    }

    protected Inventory getSellerInventory() {

        if (this.sellerInv == null) {
            this.sellerInv = Inventory.getInventoryByKey(this.getData().seller.key);
        }


        return this.sellerInv;
    }


    protected Inventory getBuyerInventory() {

        if (this.buyerInv == null) {

            this.buyerInv = Inventory.getInventoryByKey(this.getData().buyer.key);
        }

        return this.buyerInv;
    }


    protected InventoryManager getSellerInventoryManager() {
        if (this.sellerMgr == null) {
            this.sellerMgr = new InventoryManager(this.getSellerInventory());
        }
        return this.sellerMgr;
    }

    public InventoryManager getBuyerInventoryManager() {
        if (this.buyerMgr == null) {
            this.buyerMgr = new InventoryManager(this.getBuyerInventory());
        }

        return this.buyerMgr;
    }


    public boolean checkQty(SaleCreationLineItemDTO item, InventoryManager sourceInv) {

        Sku sku = Sku.getSku(item.skuPrice.sku);
        return sourceInv.canPerform(sku, item.qty);
    }


    public double calculateSaleTotal() {
        double total = 0;
        for (SaleCreationLineItemDTO item : this.getData().items) {
            double subtotal = item.qty * item.skuPrice.price + item.adjustment;
            total += subtotal;
        }
        return total;
    }


    public boolean balances() {
        return Math.abs(this.calculatePaymentTotal() - this.calculateSaleTotal()) < 0.01;
    }


    public double calculatePaymentTotal() {
        double total = this.getData().cash;
        for (SaleCreationPaymentLineDTO line : this.getData().payments) {
            total += line.amount;
        }
        return total;
    }


}
