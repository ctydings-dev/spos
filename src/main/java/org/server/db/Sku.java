package org.server.db;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import org.dto.SkuDTO;
import org.util.CassGenUtils;

import java.util.List;

@Entity
@Table(name = "sku")
public class Sku extends ActiveBase {

    @Column(name = "sku")
    private String sku;

    @Column(name = "upc")
    private String upc;

    @Column(name = "description")
    private String description;

    @Column(name = "mfg_code")
    private String mfgCode;

    @Column(name = "countable")
    private Boolean countable;

    public Sku(String sku, String upc, String description, boolean countable) {
        this.setSku(sku);
        this.setUpc(upc);
        this.description = description;
        this.countable = countable;

    }

    public Sku(String sku, String description) {
        this.setSku(sku);
        this.setUpc(sku);
        this.description = description;
        this.countable = true;

    }

    public Sku(String sku, String description, boolean active) {
        super(active);
        this.setSku(sku);
        this.setUpc(sku);
        this.description = description;
        this.countable = true;
    }

    public Sku(boolean active) {
        super(active);
        this.countable = true;
    }

    public Sku() {

    }

    public Sku(String sku, String upc, String description) {
        this.setSku(sku);
        this.setUpc(upc);
        this.description = description;
    }

    @Override
    protected Log createLog(String tableName, User user) {
        return new Log(tableName, this.getId(), user, LogType.SKU, "SKU CREATED");

    }

    public static Sku createSku(SkuDTO source) {

        Sku created = new Sku(source.sku, source.description, source.active);

        if (CassGenUtils.hasValue(source.upc) == true) {
            created.setUpc(source.upc);
        }

        if (CassGenUtils.hasValue(source.mfgCode) == true) {
            created.setUpc(source.mfgCode);
        }

        created.save();
        return created;
    }

    public static void updateSku(SkuDTO source) {

        Sku toUpdate = Sku.getSkuByKey(source.key);

        if (CassGenUtils.hasValue(source.description) == true) {
            toUpdate.setDescription(source.description);
        }

        if (CassGenUtils.hasValue(source.sku) == true) {
            toUpdate.setUpc(source.sku);
        }

        if (CassGenUtils.hasValue(source.upc) == true) {
            toUpdate.setUpc(source.upc);
        }

        if (CassGenUtils.hasValue(source.mfgCode) == true) {
            toUpdate.setUpc(source.mfgCode);
        }

        toUpdate.updateActive(source.active);
        toUpdate.update();

    }

    public SkuDTO toDTO() {
        SkuDTO ret = new SkuDTO(this.getActiveDTO());
        ret.sku = this.getSku();
        ret.upc = this.getUpc();
        ret.mfgCode = this.getMfgCode();
        ret.description = this.getDescription();
        return ret;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku.trim().toUpperCase();
    }

    public String getUpc() {
        return upc;
    }

    public void setUpc(String upc) {
        this.upc = upc.trim().toUpperCase();
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getMfgCode() {
        return mfgCode;
    }

    public void setMfgCode(String mfgCode) {
        this.mfgCode = mfgCode.trim().toUpperCase();
    }

    public static List<Sku> getSkus() {
        String hql = "SELECT cust FROM Sku cust WHERE cust.active = :active";
        return getSession()
                .createQuery(hql, Sku.class)
                .setParameter("active", true)
                .getResultList();
    }

    public static Sku getSku(String code) {
        code = code.trim().toUpperCase();
        String hql = "SELECT cust FROM Sku cust WHERE cust.sku = :code AND cust.active = :active";
        return getSession()
                .createQuery(hql, Sku.class)
                .setParameter("code", code)
                .setParameter("active", true)
                .uniqueResult();
    }

    public static Sku getSkuByKey(String code) {
        code = code.trim().toUpperCase();
        String hql = "SELECT cust FROM Customer cust WHERE cust.id = :code";
        return getSession()
                .createQuery(hql, Sku.class)
                .setParameter("code", code)
                .uniqueResult();
    }

    public static Sku getSku(SkuDTO source) {

        if (CassGenUtils.hasValue(source.key)) {
            return getSkuByKey(source.key);
        }
        return getSku(source.sku);
    }

    public static List<SkuDTO> getSkuDTOs() {

        List<SkuDTO> ret = getSkus().stream().map(entry -> entry.toDTO()).toList();

        return ret;
    }

    @Override
    public String getTableName() {
        return "SKU";
    }
}
