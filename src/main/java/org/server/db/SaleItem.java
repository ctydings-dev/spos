package org.server.db;

import jakarta.persistence.*;
import org.dto.SaleItemDTO;
import org.util.CassGenUtils;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "sale_item")
public class SaleItem extends Base {


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sale")
    private Sale sale;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "inventory_action")
    private InventoryAction inventoryAction;

    @Column(name = "include_price")
    private boolean include_price;


    public SaleItem() {
        this.include_price = true;
    }


    public SaleItem(Sale sale, InventoryAction action) {
        this.sale = sale;
        this.inventoryAction = action;
        this.include_price = true;
        this.sale.updateTotal(this);
    }


    public SaleItem(Sale sale, InventoryAction action, boolean includePrice) {
        this.sale = sale;
        this.inventoryAction = action;
        this.include_price = includePrice;
        this.sale.updateTotal(this);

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


    public SaleItemDTO toDTO() {
        SaleItemDTO ret = new SaleItemDTO();
        ret.saleKey = this.getSale().getIdString();
        ret.invAction = this.getInventoryAction().toDTO();
        return ret;
    }

    public boolean isPO() {
        return this.getInventoryAction().getType() == InventoryActionType.PURCHASE_ORDER;
    }


    public boolean isInclude_price() {
        return include_price;
    }

    @Override
    protected Log createLog(String tableName, User user) {
        return new Log(tableName, this.getId(), user, LogType.SALE, "SALE ITEM ADDED");

    }

    public static SaleItem getSaleItemByKey(String key) {
        UUID uuid = CassGenUtils.toUUID(key);
        String hql = "SELECT entry FROM SaleItem entry WHERE entry.id = :id";
        return getSession()
                .createQuery(hql, SaleItem.class)
                .setParameter("id", uuid)
                .uniqueResult();
    }


    @Override
    public String getTableName() {
        return "SALE_ITEM";
    }
}
