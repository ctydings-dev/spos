package org.dto;

public class BaseDTO {

    public String key;

    public BaseDTO() {
    }

    public BaseDTO(BaseDTO base) {
        this.key = base.key;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }


}
