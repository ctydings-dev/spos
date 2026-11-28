package org.server.db;

import jakarta.persistence.*;
import org.dto.SkuPriceDTO;

@Entity
@Table(name = "sku_price")
public class SkuPrice extends ActiveBase {


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sku")
    private Sku sku;

    @Column(name = "price")
private double price;

    public SkuPrice(Sku sku, double price) {
        this.sku = sku;
        this.price = price;
    }

    public Sku getSku() {
        return sku;
    }

    public double getPrice() {
        return price;
    }

    public String getTableName() {
        return "SKU_PRICE";
    }



    public SkuPrice getSkuPrice(Sku sku, double price){
        if(hasPrice(sku, price) == true){
            String stmt=  "SELECT * FROM SkuPrice qty WHERE qty.price = :price AND qty.sku = :sku AND qty.active = 1";
              /*  NativeQuery<Country> query = getSession().createNativeQuery(stmt, SkuPrice.class);
                query.setParameter("code", countryCode);
                return query.getSingleResult();*/
        }
        SkuPrice ret = new SkuPrice(sku, price);
        ret.save();
        return ret;
    }



    public static boolean hasPrice(Sku sku, double price) {
        String hql = "SELECT COUNT(qty) FROM SkuPrice qty WHERE qty.price = :price AND qty.sku = :sku AND qty.active = 1";

        Long count = getSession()
                .createQuery(hql, Long.class)
                .setParameter("price", price)
                .setParameter("sku", sku)
                .uniqueResult();

        return count != null && count > 0;
    }





    protected Log createLog(String tableName, User user) {
        return  new Log(tableName, user, LogType.PRICE, "SKU PRICE ADDED");


    }


    public SkuPriceDTO toDTO(){

        SkuPriceDTO ret = new SkuPriceDTO(this.getActiveDTO());
        ret.sku = this.getSku().toDTO();
        ret.price = this.getPrice();
        return ret;

    }






}