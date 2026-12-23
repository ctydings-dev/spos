package org.server.db;

import jakarta.persistence.*;
import org.dto.InventoryDTO;
import org.dto.InventoryInformationDTO;
import org.util.CassGenUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "inventory")
public class Inventory extends Base {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer")
    private Customer customer;

    @Column(name = "code")
    private String name;

    @Column(name = "description")
    private String description;

    @Column(name = "mfg")
    private boolean isMfg;

    @Column(name = "inventory_order")
    private int order;

    public Inventory() {
        order = 0;
    }

    public Inventory(Customer customer, String name, String description) {
        this.customer = customer;
        this.name = name;
        this.description = description;
        this.order = 0;
    }

    public Inventory(Customer customer, String name, String description, boolean isMfg) {
        this.customer = customer;
        this.name = name;
        this.description = description;
        this.isMfg = isMfg;
        this.order = 0;
    }


    public List<InventoryQty> getInventoryQtys() {
        return InventoryQty.getInventoryQtysForInventory(this);
    }


    public List<InventoryPrice> getInventoryPrices() {
        return InventoryPrice.getInventoryPricesForInventory(this);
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

    public static Inventory getInventory(InventoryDTO dto) {
        return getInventoryByKey(dto.key);
    }


    public static Inventory getInventoryByKey(String key) {
        UUID uuid = CassGenUtils.toUUID(key);
        String hql = "SELECT entry FROM Inventory entry WHERE entry.id = :id";
        return getSession()
                .createQuery(hql, Inventory.class)
                .setParameter("id", uuid)
                .uniqueResult();
    }

    public static Inventory getInventoryForCustomer(Customer cust) {
        return getInventoryForCustomer(cust.getId());
    }

    public static Inventory getInventoryForCustomer(UUID cust) {
        return getInventoryForCustomer(cust.toString());
    }


    public static Inventory getInventoryForCustomer(String code) {

        Customer cust = Customer.getCustomerByCode(code);
        String hql = "SELECT entry FROM Inventory entry WHERE entry.customer = :key ORDER BY order ASC LIMIT 1";
        return getSession()
                .createQuery(hql, Inventory.class)
                .setParameter("key", cust)
                .uniqueResult();
    }


    public InventoryInformationDTO getInventoryInformation() {
        InventoryInformationDTO ret = new InventoryInformationDTO();

        ret.inventory = this.toDTO();

        ret.prices = new ArrayList();
        ret.stock = new ArrayList<>();
        List<InventoryPrice> prices = this.getInventoryPrices();
        List<InventoryQty> qtys = this.getInventoryQtys();


        for (InventoryPrice price : prices) {
            ret.prices.add(price.getSkuPrice().toDTO());
        }

        for (InventoryQty qty : qtys) {
            ret.stock.add(qty.toDTO());

        }
        return ret;
    }


    public boolean canPerformTransfer(Sku sku, int qty) {
        return InventoryQty.canPerform(this, sku, qty);
    }

    public void setMfg(boolean mfg) {
        isMfg = mfg;
    }
}
