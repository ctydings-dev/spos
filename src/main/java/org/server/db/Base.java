package org.server.db;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import org.dto.BaseDTO;
import org.hibernate.SessionFactory;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.UUID;

@MappedSuperclass
public abstract class Base<T> extends DBObject {

    private static String currentUser = "DEFAULT";

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @JdbcTypeCode(SqlTypes.CHAR)
    private UUID id;

    private static SessionFactory sessionFactory;

    public UUID getId() {
        return id;
    }

    public String getIdString() {
        return this.getId().toString();
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public BaseDTO getBaseDTO() {
        BaseDTO ret = new BaseDTO();
        ret.key = this.getIdString();
        return ret;
    }

    public boolean equals(Base toCheck) {

        String idA = this.getId().toString().trim();
        String idB = toCheck.getId().toString().trim();
        return idA.equals(idB);


    }


    @Override
    protected Log createUpdateLog(String tableName, User user) {
        return new Log(tableName, this.getId(), user, LogType.UPDATE, "ROW UPDATED");

    }

    protected Log createLog(String tableName, User user) {
        return new Log(tableName, this.getId(), user, LogType.CREATE, "ROW CREATED");

    }

}
