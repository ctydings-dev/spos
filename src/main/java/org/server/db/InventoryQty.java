package org.server.db;

import jakarta.persistence.*;
import org.dto.InventoryQtyDTO;

import java.util.List;

@Entity
@Table(name = "inventory_qty")
public class InventoryQty extends DBObject {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)

    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "inventory")
    private Inventory inventory;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sku")
    private Sku sku;

    @Column(name = "qty")
    private Integer qty;

    public InventoryQty(Integer id, Inventory inventory, Sku sku, Integer qty) {
        this.id = id;
        this.inventory = inventory;
        this.sku = sku;
        this.qty = qty;
    }

    public InventoryQty() {
    }

    public InventoryQty(Inventory inventory, Sku sku, Integer qty) {
        this.inventory = inventory;
        this.sku = sku;

        this.qty = qty;
    }

    protected boolean requriesLog() {
        return false;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public void setInventory(Inventory inventory) {
        this.inventory = inventory;
    }

    public Sku getSku() {
        return sku;
    }

    public void setSku(Sku sku) {
        this.sku = sku;
    }

    public Integer getQty() {
        return qty;
    }

    public void setQty(Integer qty) {
        this.qty = qty;
    }


    protected void updateQty(Integer toUpdate) {
        this.qty = this.qty + toUpdate;
        this.update();
    }

    public void removeQty(Integer toRemove) {
        this.updateQty(Math.abs(toRemove) * -1);
    }

    public void addQty(Integer toAdd) {

        this.updateQty(Math.abs(toAdd));

    }


    public String getTableName() {
        return "INVENTORY_QTY";
    }

    public static InventoryQty getEntry(Inventory host, Sku sku) {

        if (hasEntry(host, sku) == false) {
            InventoryQty ret = new InventoryQty(host, sku, 0);
            ret.save();
            return ret;
        }

        String hql = "SELECT qty FROM InventoryQty qty WHERE qty.inventory = :inv AND qty.sku = :sku";

        return getSession()
                .createQuery(hql, InventoryQty.class)
                .setParameter("inv", host)
                .setParameter("sku", sku)
                .uniqueResult();

    }

    public static boolean canPerform(Inventory inv, Sku sku, int qty) {
        if (qty <= 0) {
            return true;
        }


        return getEntry(inv, sku).getQty() >= qty;


    }

    public static List<InventoryQty> getInventoryQtysForInventory(Inventory toUse) {
        String hql = "SELECT entry FROM InventoryQty entry WHERE entry.inventory = :toUse";
        return getSession()
                .createQuery(hql, InventoryQty.class)
                .setParameter("toUse", toUse)
                .getResultList();
    }

    public InventoryQtyDTO toDTO() {
        InventoryQtyDTO ret = new InventoryQtyDTO();

        ret.sku = this.getSku().toDTO();

        ret.qty = this.getQty();

        ret.key = this.getId();
        return ret;

    }

    public static boolean hasEntry(Inventory host, Sku sku) {
        String hql = "SELECT COUNT(qty) FROM InventoryQty qty WHERE qty.inventory = :inv AND qty.sku = :sku";

        Long count = getSession()
                .createQuery(hql, Long.class)
                .setParameter("inv", host)
                .setParameter("sku", sku)
                .uniqueResult();

        return count != null && count > 0;
    }

    protected Log createUpdateLog(String tableName, User user) {
        return new Log(tableName, this.id, user, LogType.UPDATE, "INVENTORY QTY UPDATED");

    }

    protected Log createLog(String tableName, User user) {
        return new Log(tableName, this.id, user, LogType.INVENTORY, "SKU ADDED TO INVENTORY");

    }

}
