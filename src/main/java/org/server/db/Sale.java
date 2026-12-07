package org.server.db;

import jakarta.persistence.*;
import org.dto.SaleDTO;
import org.util.CassGenUtils;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "sale")
public class Sale extends ActiveBase {


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "buyer")
    private Customer buyer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "seller")
    private Customer seller;

    @Column(name = "name")
    private String name;

    @Column(name = "code")
    private String code;


    @Column(name = "notes")
    private String notes;

    @Column(name = "cash")
    private double cash;

    @Column(name = "total")
    private double total;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 16)
    private SaleStatusType type;

    @Column(name = "time")
    private java.sql.Timestamp sqlTimestamp;


    public Sale() {
        this.cash = 0;
    }

    public Sale(Customer buyer, Customer seller, String code, String name, String notes, SaleStatusType type, double cash) {
        this.buyer = buyer;
        this.seller = seller;
        this.name = name;
        this.notes = notes;
        this.type = type;
        this.code = code;
        this.cash = cash;
    }


    public Sale(Customer buyer, Customer seller, String code, String name, String notes, SaleStatusType type) {

        this.buyer = buyer;
        this.seller = seller;
        this.name = name;
        this.notes = notes;
        this.type = type;
        this.code = code;
        this.cash = 0;
        this.total = 0;
    }

    public Sale(Customer buyer, Customer seller, String code, String name, String notes) {

        this.buyer = buyer;
        this.seller = seller;
        this.name = name;
        this.notes = notes;
        this.type = SaleStatusType.COMPLETED;
        this.code = code;
        this.cash = 0;
        this.total = 0;
    }

    public String getName() {
        return name;
    }

    public String getCode() {
        return code;
    }

    public String getNotes() {
        return notes;
    }

    public Customer getBuyer() {
        return buyer;
    }

    public double getCash() {
        return cash;
    }

    public double getTotal() {
        return total;
    }

    public SaleStatusType getType() {
        return type;
    }

    public Timestamp getSqlTimestamp() {
        return sqlTimestamp;
    }

    public static Sale getSaleByKey(String key) {
        UUID uuid = CassGenUtils.toUUID(key);
        String hql = "SELECT entry FROM Sale entry WHERE entry.id = :id";
        return getSession()
                .createQuery(hql, Sale.class)
                .setParameter("id", uuid)
                .uniqueResult();
    }

    public static Sale getSaleByCode(String code) {
        String hql = "SELECT entry FROM Sale entry WHERE entry.code = :code";
        return getSession()
                .createQuery(hql, Sale.class)
                .setParameter("code", code)
                .uniqueResult();
    }


    public static List<Sale> getSalesForCustomer(Customer cust) {
        String hql = "SELECT DISTINCT(sale) FROM Sale sale INNER JOIN SaleItem saleItem ON sale.id = saleItem.sale " +
                "INNER JOIN InventoryAction iva  ON saleItem.inventoryAction = iva.id INNER JOIN Inventory inv " +
                "ON iva.destination = inv.id INNER JOIN Customer cust ON inv.customer = cust.id WHERE cust = :cst";
        return getSession()
                .createQuery(hql, Sale.class)
                .setParameter("cst", cust)
                .getResultList();
    }

    public void setType(SaleStatusType type) {
        this.type = type;
    }

    public void setCash(double cash) {
        this.cash = cash;
    }

    @Override
    protected Log createLog(String tableName, User user) {
        return new Log(tableName, this.getId(), user, LogType.SALE, "SALE CREATED");

    }


    public void updateTotal(SaleItem item) {

        if (item.isInclude_price() == true) {
            this.total += item.getInventoryAction().getTotal();

            this.updateWOLog();
        }


    }

    public static String createCode() {
        String hql = "SELECT COUNT(qty) FROM Sale qty";
        Long count = getSession()
                .createQuery(hql, Long.class)
                .uniqueResult();
        return "SALE-" + count;
    }


    public boolean isPO() {

        List<SaleItem> items = SaleItem.getItemsForSale(this);
        for (SaleItem item : items) {
            if (item.isPO() == true) {
                return true;
            }

        }

        return false;

    }


    public SaleDTO toDTO() {
        SaleDTO ret = new SaleDTO();
        ret.code = code;
        ret.key = this.getIdString();
        ret.name = this.getName();
        ret.buyer = this.getBuyer().toDTO();
        ret.cash = this.getCash();
        ret.time = this.getSqlTimestamp().toString();
        ret.items = new ArrayList();
        ret.isPO = this.isPO();
        List<SaleItem> items = SaleItem.getItemsForSale(this);
        for (SaleItem item : items) {
            ret.items.add(item.toDTO());
        }
        return ret;
    }


    @Override
    public String getTableName() {
        return "SALE";
    }
}
