package org.server.db;

import jakarta.persistence.*;
import org.dto.InventoryDTO;
import org.util.CassGenUtils;

@Entity
@Table(name = "inventory")
public class Inventory extends Base {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer")
    private Customer customer;

    @Column(name = "name")
    private String name;

    @Column(name = "description")
    private String description;

    @Column(name = "mfg")
    private boolean isMfg;

    @Column(name = "primary")
    private boolean primary;

    public Inventory() {
    }

    public Inventory(Customer customer, String name, String description) {
        this.customer = customer;
        this.name = name;
        this.description = description;
    }

    public Inventory(Customer customer, String name, String description, boolean isMfg) {
        this.customer = customer;
        this.name = name;
        this.description = description;
        this.isMfg = isMfg;
    }

    public InventoryDTO toDTO() {
        InventoryDTO ret = new InventoryDTO(this.getBaseDTO());
        ret.name = this.getName();
        ret.description = this.getDescription();
        ret.isMfg = this.isMfg();
        ret.customer = this.getCustomer().toDTO();
        return ret;
    }

    public String getTableName() {
        return "INVENTORY";
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isMfg() {
        return isMfg;
    }

    public static Inventory createInventory(InventoryDTO source) {
        Customer cust = Customer.getCustomerByKey(source.customer.key);

        Inventory newInv = new Inventory(cust, source.name, source.description, source.isMfg == true);

        newInv.save();
        return newInv;

    }

    public static Inventory getInventoryByKey(String key) {
        key = key.trim();
        String hql = "SELECT entry FROM Inventory entry WHERE entry.id = :key";
        return getSession()
                .createQuery(hql, Inventory.class)
                .setParameter("key", key)
                .uniqueResult();
    }

    public static Inventory getInvnetoryForCustomer(String key) {
        key = key.trim();
        String hql = "SELECT entry FROM Inventory entry WHERE entry.customer = :key";
        return getSession()
                .createQuery(hql, Inventory.class)
                .setParameter("key", key)
                .uniqueResult();
    }

    public void setMfg(boolean mfg) {
        isMfg = mfg;
    }
}
