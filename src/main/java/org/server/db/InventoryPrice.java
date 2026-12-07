package org.server.db;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "inventory_price")
public class InventoryPrice extends DBObject {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)

    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "inventory")
    private Inventory inventory;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sku_price")
    private SkuPrice sku;

    public InventoryPrice(Inventory inventory, SkuPrice sku) {
        this.inventory = inventory;
        this.sku = sku;

    }

    public InventoryPrice() {
    }

    public static List<InventoryPrice> getInventoryPricesForInventory(Inventory toUse) {
        String hql = "SELECT entry FROM InventoryPrice entry WHERE entry.inventory = :toUse";
        return getSession()
                .createQuery(hql, InventoryPrice.class)
                .setParameter("toUse", toUse)
                .getResultList();
    }


    public static InventoryPrice addSkuPrice(Inventory inv, SkuPrice sp) {
        if (hasSkuPrice(inv, sp) == true) {
            return getSkuPrice(inv, sp);
        }

        InventoryPrice newIp = new InventoryPrice(inv, sp);
        newIp.save();
        return newIp;
    }


    public static InventoryPrice getSkuPrice(Inventory inv, SkuPrice sp) {
        String hql = "SELECT entry FROM InventoryPrice entry WHERE entry.inventory =:inv AND entry.sku =:sp";

        return getSession()
                .createQuery(hql, InventoryPrice.class)
                .setParameter("inv", inv)
                .setParameter("sp", sp)
                .uniqueResult();


    }

    public static SkuPrice getMaxSkuPrice(Inventory inv, Sku sku) {

        int maxIndex = 0;
        List<SkuPrice> availablePrices = getSkuPrices(inv, sku);
        double maxPrice = availablePrices.get(0).getPrice();

        for (int index = 1; index < availablePrices.size(); index++) {

            if (maxPrice < availablePrices.get(index).getPrice()) {

                maxPrice = availablePrices.get(index).getPrice();
                maxIndex = index;
            }
        }
        return availablePrices.get(maxIndex);
    }

    public static List<SkuPrice> getSkuPrices(Inventory inv, Sku sku) {
        return getSkuPrices(inv, sku.getId().toString());

    }

    public static List<SkuPrice> getSkuPrices(Inventory inv, String skuId) {
        String hql = "SELECT entry.sku FROM InventoryPrice entry INNER JOIN SkuPrice sp WHERE entry.inventory =:inv AND sp.id =:skuId";
        return getSession()
                .createQuery(hql, SkuPrice.class)
                .setParameter("inv", inv)
                .setParameter("skuId", skuId)
                .getResultList();
    }


    public static boolean hasSkuPrice(Inventory inv, SkuPrice sp) {
        String hql = "SELECT COUNT(entry) FROM InventoryPrice entry WHERE entry.inventory =:inv AND entry.sku =:sp";

        Long count = getSession()
                .createQuery(hql, Long.class)
                .setParameter("inv", inv)
                .setParameter("sp", sp)
                .uniqueResult();

        return count != null && count > 0;

    }


    protected boolean requriesLog() {
        return false;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public void setInventory(Inventory inventory) {
        this.inventory = inventory;
    }

    public Integer getId() {
        return id;
    }

    public SkuPrice getSkuPrice() {
        return sku;
    }

    public String getTableName() {
        return "INVENTORY_PRICE";
    }


    protected Log createLog(String tableName, User user) {
        return new Log(tableName, this.id, user, LogType.INVENTORY, "PRICE ADDED TO INVENTORY");

    }
}
