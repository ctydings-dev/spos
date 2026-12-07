package org.server.db;

import jakarta.persistence.*;
import org.dto.InventoryActionDTO;

import java.sql.Timestamp;
import java.util.List;

@Entity
@Table(name = "inventory_action")
public class InventoryAction extends Base {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sku_price")
    private SkuPrice sku;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "source")
    private Inventory source;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "destination")
    private Inventory destination;

    @Column(name = "qty")
    private Integer qty;

    @Column(name = "adjustment")
    private double adjustment;

    @Enumerated(EnumType.STRING)
    @Column(name = "action_type", length = 16)
    private InventoryActionType type;

    @Column(name = "time")
    private java.sql.Timestamp sqlTimestamp;

    public InventoryAction(Inventory dest, SkuPrice sku, InventoryActionType type, Integer value) {
        this.sku = sku;
        this.qty = value;
        this.type = type;
        this.destination = dest;
        this.adjustment = 0;
    }

    public InventoryAction(Inventory source, Inventory destination, InventoryActionType type, SkuPrice sku, Integer value) {
        this.sku = sku;
        this.qty = value;
        this.type = type;
        this.source = source;
        this.destination = destination;
        this.adjustment = 0;
    }

    public InventoryAction(Inventory source, Inventory destination, InventoryActionType type, SkuPrice sku, Integer value, double adj) {
        this.sku = sku;
        this.qty = value;
        this.type = type;
        this.source = source;
        this.destination = destination;
        this.adjustment = adj;
    }

    public InventoryAction() {

    }


    public String getTableName() {
        return "INVENTORY_ACTION";
    }

    public double getTotal() {
        return this.getQty() * this.getSkuPrice().getPrice() + this.getAdjustment();
    }


    @Override
    protected Log createLog(String tableName, User user) {
        return new Log(tableName, this.getId(), user, LogType.INVENTORY, "INVENTORY ACTION - " + this.getType());

    }

    public static InventoryAction createInventoryAction(InventoryActionDTO source) {
        Inventory inv = Inventory.getInventoryByKey(source.source.key);
        SkuPrice skuPrice = SkuPrice.getSkuPrice(source.skuPrice);
        InventoryAction newAction = new InventoryAction(inv, skuPrice, source.type, source.qty);
        if (source.adjustment != null) {
            newAction.setAdjustment(source.adjustment);
        }

        newAction.save();
        return newAction;
    }


    public InventoryActionDTO toDTO() {
        InventoryActionDTO ret = new InventoryActionDTO(this.getBaseDTO());
        if (this.getSource() != null) {
            ret.source = this.getSource().toDTO();
        }
        ret.qty = this.getQty();
        ret.destination = this.getDestination().toDTO();
        ret.skuPrice = this.getSkuPrice().toDTO();
        ret.time = this.getSqlTimestamp().toString();
        ret.adjustment = this.getAdjustment();
        ret.type = this.getType();
        return ret;
    }

    public static List<InventoryAction> getActionsForInventory(Inventory inv) {
        String hql = "SELECT acts FROM InventoryAction acts WHERE acts.source = :inv";
        return getSession()
                .createQuery(hql, InventoryAction.class)
                .setParameter("inv", inv)
                .getResultList();
    }

    public SkuPrice getSkuPrice() {
        return sku;
    }


    public Inventory getSource() {
        return source;
    }

    public Inventory getDestination() {
        return destination;
    }

    public void setAdjustment(double adjustment) {
        this.adjustment = adjustment;
    }

    public Integer getQty() {
        return qty;
    }

    public Sku getSku() {
        return this.getSkuPrice().getSku();
    }

    public InventoryActionType getType() {
        return type;
    }

    public double getAdjustment() {
        return adjustment;
    }

    public Timestamp getSqlTimestamp() {
        return sqlTimestamp;
    }
}
