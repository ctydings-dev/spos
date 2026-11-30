package org.server.db;

import jakarta.persistence.*;

import java.sql.Timestamp;
import java.util.List;

@Entity
@Table(name = "sale")
public class Sale extends ActiveBase {


    @Column(name = "name")
    private String name;

    @Column(name = "code")
    private String code;


    @Column(name = "notes")
    private String notes;

    @Column(name = "cash")
    private double cash;


    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 16)
    private SaleStatusType type;

    @Column(name = "time")
    private java.sql.Timestamp sqlTimestamp;


    public Sale() {
        this.cash = 0;
    }

    public Sale(String code, String name, String notes, SaleStatusType type, double cash) {

        this.name = name;
        this.notes = notes;
        this.type = type;
        this.code = code;
        this.cash = cash;
    }


    public Sale(String code, String name, String notes, SaleStatusType type) {

        this.name = name;
        this.notes = notes;
        this.type = type;
        this.code = code;
        this.cash = 0;
    }

    public Sale(String code, String name, String notes) {

        this.name = name;
        this.notes = notes;
        this.type = SaleStatusType.COMPLETED;
        this.code = code;
        this.cash = 0;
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

    public SaleStatusType getType() {
        return type;
    }

    public Timestamp getSqlTimestamp() {
        return sqlTimestamp;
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

    public void setCash(double cash) {
        this.cash = cash;
    }

    @Override
    public String getTableName() {
        return "SALE";
    }
}
