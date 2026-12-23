package org.server.db;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import org.dto.CustomerDTO;
import org.util.CassGenUtils;

import java.util.List;

@Entity
@Table(name = "customer")
public class Customer extends ActiveBase {

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "middle_name")
    private String middleName;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "code")
    private String code;

    @Column(name = "description")
    private String descripation;

    public Customer(String code, String firstName, String middleName, String lastName) {
        if (CassGenUtils.hasValue(middleName) == false) {
            middleName = "";
        }


        this.firstName = firstName.trim();
        this.middleName = middleName.trim();
        this.lastName = lastName.trim();
        this.code = code.trim().toUpperCase();
    }

    public Customer() {

    }

    @Override
    public String getTableName() {
        return "CUSTOMER";
    }

    public CustomerDTO toDTO() {
        CustomerDTO ret = new CustomerDTO(this.getActiveDTO());
        ret.firstName = this.getFirstName();
        ret.middleName = this.getMiddleName();
        ret.lastName = this.getLastName();
        ret.code = this.getCode();
        return ret;
    }

    public static String createCode() {
        String hql = "SELECT COUNT(qty) FROM Customer qty";

        Long count = getSession()
                .createQuery(hql, Long.class)
                .uniqueResult();

        return "CUST-" + count;

    }

    public static Customer createCustomer(CustomerDTO data) {

        if (CassGenUtils.hasValue(data.code) == false) {

            data.code = Customer.createCode();
        }


        Customer newCust = new Customer(data.code, data.firstName, data.middleName, data.lastName);
        newCust.save();
        return newCust;
    }

    public static Customer getCustomer(CustomerDTO source) {

        if (CassGenUtils.hasValue(source.code)) {
            return getCustomerByCode(source.code);
        }


        if (CassGenUtils.hasValue(source.key)) {
            return getCustomerByKey(source.key);
        }
        return createCustomer(source);

    }

    public static Customer getCustomerByCode(String code) {
        code = code.trim().toUpperCase();
        String hql = "SELECT cust FROM Customer cust WHERE cust.code = :code";
        return getSession()
                .createQuery(hql, Customer.class)
                .setParameter("code", code)
                .uniqueResult();
    }

    public static Customer getCustomerByKey(String key) {
        key = key.trim();

        String hql = "SELECT cust FROM Customer cust WHERE cust.id = :key";
        return getSession()
                .createQuery(hql, Customer.class)
                .setParameter("key", key)
                .uniqueResult();
    }

    public static List<Customer> getCustomers() {
        String hql = "SELECT cust FROM Customer cust WHERE cust.active = :active";
        return getSession()
                .createQuery(hql, Customer.class)
                .setParameter("active", true)
                .getResultList();
    }

    public static boolean hasEntry(String code) {
        String hql = "SELECT cust FROM Customer cust WHERE cust.code = :code";

        Long count = getSession()
                .createQuery(hql, Long.class)
                .setParameter("code", code)
                .uniqueResult();

        return count != null && count > 0;
    }

    public static List<CustomerDTO> getCustomerDTOs() {

        List<CustomerDTO> ret = getCustomers().stream().map(entry -> entry.toDTO()).toList();

        return ret;
    }

    public String getDescripation() {
        return descripation;
    }

    public void setDescripation(String descripation) {
        this.descripation = descripation;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }
}
