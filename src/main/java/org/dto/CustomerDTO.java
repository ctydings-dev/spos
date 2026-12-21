package org.dto;

import java.util.List;

public class CustomerDTO extends ActiveBaseDTO {

    public CustomerDTO() {

    }

    public CustomerDTO(ActiveBaseDTO base) {
        super(base);
    }

    public String code;
    public String firstName;
    public String middleName;
    public String lastName;

    public List<SaleDTO> sales;


    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
}
