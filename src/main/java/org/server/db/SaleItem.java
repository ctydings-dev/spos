package org.server.db;

import jakarta.persistence.*;
import org.dto.SaleItemDTO;

import java.util.List;

@Entity
@Table(name = "sale_item")
public class SaleItem extends Base {


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sale")
    private Sale sale;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "inventory_action")
    private InventoryAction inventoryAction;

    @Column(name = "adjustment")
    private Double adjustment;


    public SaleItem() {

    }

    public SaleItem(Sale sale, InventoryAction action, double adjustment) {

        this.sale = sale;
        this.inventoryAction = action;
        this.adjustment = adjustment;
    }


    public SaleItem(Sale sale, InventoryAction action) {
        this.sale = sale;
        this.inventoryAction = action;
        this.adjustment = 0.0;
    }

    public static List<SaleItem> getItemsForSale(Sale sale) {
        String hql = "SELECT entry FROM SaleItem entry WHERE entry.sale = :toUse";
        return getSession()
                .createQuery(hql, SaleItem.class)
                .setParameter("toUse", sale)
                .getResultList();
    }

    public Sale getSale() {
        return sale;
    }

    public InventoryAction getInventoryAction() {
        return inventoryAction;
    }

    public Double getAdjustment() {
        return adjustment;
    }

    public SaleItemDTO toDTO() {
        SaleItemDTO ret = new SaleItemDTO();
        ret.saleKey = this.getSale().getIdString();
        ret.invAction = this.getInventoryAction().toDTO();
        ret.adjustment = this.getAdjustment();
        return ret;
    }

    @Override
    public String getTableName() {
        return "SALE_ITEM";
    }
}
