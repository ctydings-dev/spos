package org.server.db;

import jakarta.persistence.*;

import java.sql.Timestamp;
import java.util.UUID;

@Entity
@Table(name = "log")
public class Log extends Base {

    @Column(name = "target_table")
    private String tableName;

    @Enumerated(EnumType.STRING)
    @Column(name = "type")
    private LogType type;

    @Column(name = "message")
    private String message;

    @Column(name = "user")
    private String user;

    @Column(name = "row")
    private String row;

    @Column(name = "time")
    private java.sql.Timestamp sqlTimestamp;

    @Override
    public String getTableName() {
        return getLogName();
    }

    public static String getLogName() {
        return "LOG";
    }

    public Log() {

    }

    public Log(String tableName, User user, LogType type, String message) {
        super();
        this.tableName = tableName;
        this.type = type;
        this.message = message;
        this.user = user.getName();
        sqlTimestamp = new Timestamp(System.currentTimeMillis());
    }

    public Log(String tableName, UUID row, User user, LogType type, String message) {
        super();
        this.tableName = tableName;
        this.type = type;
        this.message = message;
        this.user = user.getName();
        this.row = row.toString();
        sqlTimestamp = new Timestamp(System.currentTimeMillis());
    }

    public Log(String tableName, int row, User user, LogType type, String message) {
        super();
        this.tableName = tableName;
        this.type = type;
        this.message = message;
        this.user = user.getName();
        this.row = row + "";
        sqlTimestamp = new Timestamp(System.currentTimeMillis());
    }


    public void setTableName(String tableName) {
        this.tableName = tableName;
    }

    public LogType getType() {
        return type;
    }

    public void setType(LogType type) {
        this.type = type;
    }

    public String getMessage() {
        return message;
    }

    public String getUser() {
        return user;
    }

    public Timestamp getSqlTimestamp() {
        return sqlTimestamp;
    }

    public void update() {
        throw new IllegalArgumentException("LOG CANNOT BE UPDATED");

    }

    protected boolean requriesLog() {
        return false;
    }

}
