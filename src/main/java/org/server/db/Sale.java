package org.server.db;

import jakarta.persistence.*;

import java.sql.Timestamp;

@Entity
@Table(name = "sale")
public class Sale extends ActiveBase {


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user")
    private User user;


    @Column(name = "name")
    private String name;

    @Column(name = "code")
    private String code;


    @Column(name = "notes")
    private String notes;


    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 16)
    private SaleStatusType type;

    @Column(name = "time")
    private java.sql.Timestamp sqlTimestamp;


    public Sale() {

    }

    public Sale(User user, String code, String name, String notes, SaleStatusType type) {
        this.user = user;
        this.name = name;
        this.notes = notes;
        this.type = type;
        this.code = code;
    }

    public Sale(User user, String code, String name, String notes) {
        this.user = user;
        this.name = name;
        this.notes = notes;
        this.type = SaleStatusType.COMPLETED;
        this.code = code;
    }

    public User getUser() {
        return user;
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

    @Override
    public String getTableName() {
        return "SALE";
    }
}
