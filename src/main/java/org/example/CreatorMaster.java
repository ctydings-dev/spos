package org.example;

import org.dto.SaleCreationDTO;
import org.server.db.*;

import java.util.List;

public class CreatorMaster {

    public static User defaultUser;

    private static Customer sourceCustomer, storeCustomer, testCustomer;
    private static Inventory sourceInventory, storeInventory, testInventory;


    public static User getDefaultUser() {
        if (defaultUser == null) {
            createCache();
        }
        return defaultUser;
    }


    public static void createCache() {
        reset();
        createGeo();
        defaultUser = new User("ROOT");
        //defaultUser.save();


        testCustomer = new Customer("SXY_MTHR_FCKR", "CHRISTOPHER", "MICHAEL", "TYDINGS");
        storeCustomer = new Customer("MAIN", "DIVE", "", "ALASKA");
        sourceCustomer = new Customer("SCUBAPRO", "SCUBA", "", "PRO");
        testCustomer.save();
        storeCustomer.save();
        sourceCustomer.save();


        testInventory = new Inventory(testCustomer, "CMT_INV", "TYDINGS INVENTORY");
        storeInventory = new Inventory(storeCustomer, "DAK_INV", "STORE INVENTORY");
        sourceInventory = new Inventory(sourceCustomer, "SCUBAPRO_INV", "SCUBAPRO INVENTORY");
        testInventory.save();
        storeInventory.save();
        sourceInventory.save();
    }

    public static Sale createSale(String code, int size) {

        SaleCreationDTO data = createSaleDto(code, size);
        SaleCreator creator = new SaleCreator(storeInventory, testInventory);

        return creator.createSale(data);

    }

    public static SaleCreationDTO createSaleDto(String code, int size) {

        SaleCreator creator = new SaleCreator(storeInventory, testInventory);

        return creator.createSaleDTO(code, code, 5);
    }

    public static void generateInventory() {
        InvCreator.createInventory(sourceInventory, storeInventory);
    }


    private static void clearCache() {
        defaultUser = null;
        testCustomer = null;
    }


    public static void createGeo() {
        CountryCreator.createCountries(Base.getSession());
        List<Country> countries = Country.getAllCountries();

        Country found = Country.getCountry("US");

        CountryCreator.addUSStates(found);

    }


    public static void reset() {
        clearCache();
        Log log = new Log();
        Country tc = new Country();
        State ts = new State();
        User tu = new User("NA");
        Customer tempCust = new Customer("", "", "", "");
        Inventory tempInv = new Inventory();
        InventoryQty tiq = new InventoryQty();
        InventoryAction taq = new InventoryAction(null, null, null, null);
        SkuPrice skuPrice = new SkuPrice(null, 0);
        Sale sale = new Sale();
        SaleItem si = new SaleItem();
        Sku sku = new Sku();
        InventoryPrice ip = new InventoryPrice();
        ts.clearAll();
        log.clearAll();
        tc.clearAll();
        si.clearAll();
        sale.clearAll();
        taq.clearAll();
        tiq.clearAll();
        ip.clearAll();
        tempInv.clearAll();
        tempCust.clearAll();
        skuPrice.clearAll();
        sku.clearAll();

    }
}
