package org.server.db;

import jakarta.persistence.*;
import org.dto.InventoryQtyDTO;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.NativeQuery;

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

    public String getTableName() {
        return "INVENTORY_QTY";
    }

    public static void updateInventory(InventoryAction action) {

        int qty = action.getQty();
        qty = action.getType().convertQty(qty);

        InventoryQty toUpdate = getEntry(action.getInventory(), action.getSku());

        toUpdate.setQty(toUpdate.getQty() + qty);

        toUpdate.update();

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

}
