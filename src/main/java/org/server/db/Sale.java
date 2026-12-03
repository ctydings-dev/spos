package org.server.db;

import jakarta.persistence.*;
import org.util.CassGenUtils;

import java.sql.Timestamp;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "sale")
public class Sale extends ActiveBase {


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer")
    private Customer customer;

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

    public Sale(Customer cust, String code, String name, String notes, SaleStatusType type, double cash) {

        this.customer = cust;
        this.name = name;
        this.notes = notes;
        this.type = type;
        this.code = code;
        this.cash = cash;
    }


    public Sale(Customer cust, String code, String name, String notes, SaleStatusType type) {

        this.customer = cust;
        this.name = name;
        this.notes = notes;
        this.type = type;
        this.code = code;
        this.cash = 0;
        this.total = 0;
    }

    public Sale(Customer cust, String code, String name, String notes) {

        this.customer = cust;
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

    public Customer getCustomer() {
        return customer;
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

    @Override
    public String getTableName() {
        return "SALE";
    }
}
