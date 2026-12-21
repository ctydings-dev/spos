package org.dto;

public class ActiveBaseDTO extends BaseDTO {

    public Boolean active;

    public ActiveBaseDTO() {

    }

    public ActiveBaseDTO(ActiveBaseDTO base) {
        this.key = base.key;
        this.active = base.active;
    }

    public ActiveBaseDTO(BaseDTO base) {
        this.key = base.key;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }
}
