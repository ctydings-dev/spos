package org.example;

import org.bl.SaleManager;
import org.dto.SaleCreationDTO;
import org.dto.SaleCreationLineItemDTO;
import org.server.db.*;

import java.util.ArrayList;
import java.util.List;

public class SaleCreator {


    private Inventory source, buyer;


    private List<InventoryPrice> prices;


    public SaleCreator(Inventory source, Inventory buyer) {
        this.source = source;
        this.buyer = buyer;
        this.prices = InventoryPrice.getInventoryPricesForInventory(this.source);
    }


    public Inventory getSource() {
        return source;
    }

    public Inventory getBuyer() {
        return buyer;
    }

    public Sale createSale(SaleCreationDTO data) {
        data.buyer = this.getBuyer().toDTO();
        data.seller = this.getSource().toDTO();
        SaleManager manager = new SaleManager(data);
        return manager.processSale();
    }

    public List<InventoryPrice> getPrices() {
        return prices;
    }

    public SaleCreationDTO createSaleDTO(String name, String code, int qty) {
        SaleCreationDTO ret = new SaleCreationDTO();
        ret.name = name;
        ret.code = code;
        ret.items = generateSaleItems(qty);
        return ret;
    }

    protected List<InventoryQty> getSaleItems() {

        return InventoryQty.getInventoryQtysForInventory(this.getSource());
    }

    protected List<SaleCreationLineItemDTO> generateSaleItems(int total) {
        List<SaleCreationLineItemDTO> items = new ArrayList<>();

        for (InventoryQty qty : this.getSaleItems()) {

            if (qty.getQty() > 1) {

                SaleCreationLineItemDTO toAdd = new SaleCreationLineItemDTO();

                SkuPrice price = this.getSkuPrice(qty.getSku());
                if (price != null) {
                    toAdd.skuPrice = price.toDTO();
                    toAdd.qty = qty.getQty() / 2;
                    toAdd.adjustment = 0;
                    items.add(toAdd);
                }
            }

            if (items.size() >= total) {
                return items;
            }


        }

        throw new IllegalArgumentException("Not enough inventory to create test sale!");
    }


    public SkuPrice getSkuPrice(Sku sku) {
        String comp = sku.getId().toString();
        for (InventoryPrice toCheck : this.prices) {


            String id = toCheck.getSkuPrice().getSku().getId().toString();
            //   System.out.println("COMPARING " + comp + " TO " + id);
            if (comp.equals(id)) {
                return toCheck.getSkuPrice();
            }
        }


        return null;
    }


}
