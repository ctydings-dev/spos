package org.dto;

public class BaseDTO {

    public String key;

    public BaseDTO() {
    }

    public BaseDTO(BaseDTO base) {
        this.key = base.key;
    }

}
