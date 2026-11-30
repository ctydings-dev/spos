package org.server.db;

import jakarta.persistence.*;

import java.sql.Timestamp;

@Entity
@Table(name = "payment_adjustment")
public class PaymentAdjustment extends ActiveBase {


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "payment")
    private Payment payment;

    @Column(name = "adjustment")
    private Double adjustment;

    @Column(name = "time")
    private Timestamp sqlTimestamp;

    @Enumerated(EnumType.STRING)
    @Column(name = "adjustment_type", length = 16)
    private PaymentAdjustmentType type;


    public PaymentAdjustment() {

    }


    @Override
    public String getTableName() {
        return "PAYMENT_ADJUSTMENT";
    }
}
