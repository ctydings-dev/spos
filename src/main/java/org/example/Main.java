package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.server.db.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;

import java.util.Arrays;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
@ComponentScan(basePackages = "org.server.webservice")
public class Main {

    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        setUp();
        System.out.printf("Hello and welcome2!");
        SpringApplication.run(Main.class, args);
    }

    protected static void setUp() {
        // 1. Create a StandardServiceRegistry and explicitly tell it to load the XML config file
        StandardServiceRegistry registry = new StandardServiceRegistryBuilder().build();

        try {
            // 2. Pass the registry to MetadataSources
            Metadata sources = new MetadataSources(registry)
                    .addAnnotatedClass(org.server.db.Country.class).addAnnotatedClass(org.server.db.User.class).addAnnotatedClass(org.server.db.Log.class).addAnnotatedClass(org.server.db.State.class).addAnnotatedClass(org.server.db.Address.class)
                    .addAnnotatedClass(Sku.class)
                    .addAnnotatedClass(org.server.db.SkuDescription.class)
                    .addAnnotatedClass(org.server.db.SkuPrice.class)
                    .addAnnotatedClass(org.server.db.Customer.class)
                    .addAnnotatedClass(org.server.db.Inventory.class)
                    .addAnnotatedClass(org.server.db.InventoryAction.class)
                    .addAnnotatedClass(org.server.db.InventoryQty.class)
                    .buildMetadata();

            SessionFactory sessionFactory = sources.buildSessionFactory();

            Base.setSessionFactory(sessionFactory);
            reset();

            CountryCreator.createCountries(sessionFactory.openSession());

            User def = new User("ROOT");

            List<Country> countries = Country.getAllCountries();
            System.out.println("SIZE IS " + countries.size());

            Country found = Country.getCountry("US");

            CountryCreator.addUSStates(found);


            /*      Address adr = new Address("10030 GEBHART DR","ANCHORAGE", "99515", ak );
//adr.save();

System.out.println("NAME IS " + found.getName());

             */
            Customer chris = new Customer("SXY_MTHR_FCKR", "CHRISTOPHER", "MICHAEL", "TYDINGS");
            chris.save();

            Customer check = Customer.getCustomerByCode("SXY_MTHR_FCKR");

            System.out.println("NAME = " + check.getFirstName());

            Inventory cInv = new Inventory(chris, "CMT_INV", "TYDINGS INVENTORY");
            cInv.save();

            Customer main = new Customer("MAIN", "DIVE", "", "ALASKA");
            main.save();
            Inventory mInv = new Inventory(main, "DAK_INV", "MAIN INVENTORY");
            mInv.save();

            InvCreator.createInventory(cInv, mInv);

        } catch (Exception e) {
            StandardServiceRegistryBuilder.destroy(registry);
            e.printStackTrace();
        }
    }

    public static void reset() {

        Country tc = new Country();
        State ts = new State();
        User tu = new User("NA");
        Customer tempCust = new Customer("", "", "", "");
        Inventory tempInv = new Inventory();
        InventoryQty tiq = new InventoryQty();
        InventoryAction taq = new InventoryAction(null, null, null, null);
        SkuPrice skuPrice = new SkuPrice(null, 0);
        Sku sku = new Sku();

        ts.clearAll();

        tc.clearAll();
        taq.clearAll();
        tiq.clearAll();
        tempInv.clearAll();
        tempCust.clearAll();
        skuPrice.clearAll();
        sku.clearAll();

    }

    @Bean
    public CommandLineRunner commandLineRunner(ApplicationContext ctx) {
        return args -> {

            System.out.println("Let's inspect the beans provided by Spring Boot:");

            String[] beanNames = ctx.getBeanDefinitionNames();
            Arrays.sort(beanNames);
            for (String beanName : beanNames) {
                //    System.out.println(beanName);
            }

        };
    }

}
