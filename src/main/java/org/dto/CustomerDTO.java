package org.dto;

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
}
