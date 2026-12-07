package org.example;

import org.bl.InventoryManager;
import org.bl.SaleManager;
import org.dto.SaleCreationLineItemDTO;
import org.server.db.*;

import java.util.ArrayList;
import java.util.List;

public class InvCreator {

    private static SaleCreationLineItemDTO[] items = new SaleCreationLineItemDTO[3];
    private static int itemIndex = 0;

    public static List<SkuPrice> createInventory(Inventory host, Inventory dak) {

        List<SkuPrice> prices = new ArrayList<>();
        String code = "PO-1";


        Sale poSale = new Sale(dak.getCustomer(), host.getCustomer(), code, code, code);
        poSale.setType(SaleStatusType.COMPLETED);
        poSale.save();
        prices.addAll(createSku(host, dak, "The Explorer' Hookah Gas-Powered Setup", "F390X", 200, 0, poSale));
        prices.addAll(createSku(host, dak, "#18 Line (1 Pound Spool)", "30.100.018", 0, 0, poSale));
        prices.addAll(createSku(host, dak, "#24 Braided Nylon Line (1 lb)", "30.030.024", 0, 0, poSale));
        prices.addAll(createSku(host, dak, "#24 Line (1 Pound Spool)", "30.100.024", 0, 0, poSale));
        prices.addAll(createSku(host, dak, "#36 Line (1 Pound Spool)", "30.100.036", 0, 0, poSale));
        prices.addAll(createSku(host, dak, "#420 Stainless Steel Dive Knife", "K5-C61A-TBU", 0, 0, poSale));
        prices.addAll(createSku(host, dak, "(SRB3200)Service Kit", "4000-17", 5, 25, poSale));
        prices.addAll(createSku(host, dak, ".38 Special BP&W System (Black)", "T.038.005", 1, 335, poSale));
        prices.addAll(createSku(host, dak, ".38 Special BP&W System (Green)", "T.038.005.GR", 1, 335, poSale));
        prices.addAll(createSku(host, dak, ".38 Special BP&W System (Grey)", "T.038.005.GY", 0, 0, poSale));
        prices.addAll(createSku(host, dak, ".38 Special BP&W System (Orange)", "T.038.005.OR", 0, 0, poSale));
        prices.addAll(createSku(host, dak, ".38 Special BP&W System (Pink)", "T.038.005.PK", 0, 0, poSale));
        prices.addAll(createSku(host, dak, ".38 Special BP&W System (Yellow)", "T.038.005.YL", 1, 335, poSale));
        prices.addAll(createSku(host, dak, ".38 Special Wing (Black)", "T.038.001", 6, 402, poSale));
        prices.addAll(createSku(host, dak, ".38 Special Wing (Grey)", "T.038.001.GR", 0, 0, poSale));
        prices.addAll(createSku(host, dak, ".38 Special Wing (Orange)", "T.038.001.OR", 1, 67, poSale));
        prices.addAll(createSku(host, dak, ".38 Special Wing (Pink)", "T.038.001.PK", 1, 67, poSale));
        prices.addAll(createSku(host, dak, "0550 Protector Transport Case", "0550-000-110", 0, 0, poSale));
        prices.addAll(createSku(host, dak, "1.0m Tech SMB (Orange)", "60040-1.0", 18, 154.8, poSale));
        prices.addAll(createSku(host, dak, "1.4m Tech SMB (Orange)", "60040-1.4", 13, 169, poSale));
        prices.addAll(createSku(host, dak, "1.5mm Carbone Amara Glove (Large)", "7CNA15-L", 0, 0, poSale));
        poSale.update();
        return prices;

    }

    public static List<SkuPrice> createSku(Inventory host, Inventory dak, String desc, String sku, int qty, double price, Sale poSale) {
        if (qty < 1) {
            qty = 20;
        }
        if (price < 1) {
            price = 1;
        }


        List<SkuPrice> prices = new ArrayList<>();
        Sku toAdd = new Sku(sku, sku, desc);
        toAdd.save();
        SkuPrice skuPrice = new SkuPrice(toAdd, price, "SUPPLIER PRICE");
        skuPrice.save();
        prices.add(skuPrice);

        InventoryManager mgr = new InventoryManager(host);
        InventoryAction po = mgr.createPOItem(skuPrice, qty);
        SaleItem si = new SaleItem(poSale, po, SaleManager.PO_IS_PRICE);
        si.save();


        InventoryManager dakMng = new InventoryManager(dak);
        if (qty > 0) {
            qty = qty / 2;

            if (qty < 1) {
                qty = 1;
            }

            InventoryAction delivery = mgr.deliverItem(dakMng, skuPrice, qty);
            si = new SaleItem(poSale, delivery, !SaleManager.PO_IS_PRICE);
            si.save();
        }

        SkuPrice retail = new SkuPrice(toAdd, price * 2, "STORE PRICE");
        retail.save();
        prices.add(retail);
        dakMng.addSkuPrice(retail);
        return prices;
    }

}
