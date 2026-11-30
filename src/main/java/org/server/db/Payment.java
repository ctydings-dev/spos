package org.server.db;

import jakarta.persistence.*;

import java.sql.Timestamp;

@Entity
@Table(name = "payment")
public class Payment extends ActiveBase {


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer")
    private Customer customer;

    @Column(name = "total")
    private Double total;

    @Column(name = "is_due")
    private Boolean isDue;

    @Column(name = "hash")
    private String hash;

    @Column(name = "time")
    private java.sql.Timestamp sqlTimestamp;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_type", length = 16)
    private PaymentType type;


    public Payment() {

    }

    public Payment(Customer customer, Double total, Boolean isDue, PaymentType type) {
        this.customer = customer;
        this.total = total;
        this.isDue = isDue;
        this.type = type;
    }

    public Payment(Customer customer, Double total, Boolean isDue, Timestamp sqlTimestamp, PaymentType type) {
        this.customer = customer;
        this.total = total;
        this.isDue = isDue;
        this.sqlTimestamp = sqlTimestamp;
        this.type = type;
    }

    public void setHash(String toSet) {
        this.hash = toSet;
    }


    public Customer getCustomer() {
        return customer;
    }

    public Double getTotal() {
        return total;
    }

    public Boolean getDue() {
        return isDue;
    }

    public Timestamp getSqlTimestamp() {
        return sqlTimestamp;
    }

    public PaymentType getType() {
        return type;
    }

    @Override
    public String getTableName() {
        return "PAYMENT";
    }
}
