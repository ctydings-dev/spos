package org.server.db;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import org.dto.ActiveBaseDTO;

@MappedSuperclass
public abstract class ActiveBase extends Base {

    @Column(name = "active")
    private boolean active;

    public ActiveBase() {
        active = true;
    }

    public ActiveBase(boolean active) {
        this.active = active;

    }

    public ActiveBaseDTO getActiveDTO() {

        ActiveBaseDTO ret = new ActiveBaseDTO();
        ret.key = this.getBaseDTO().key;
        ret.active = this.active;

        return ret;

    }

    public boolean isActive() {
        return this.active;
    }

    public void setActive() {
        this.active = true;
    }

    public void setInactive() {
        this.active = false;
    }

    public void updateActive(Boolean toUpdate) {
        if (toUpdate == null) {
            return;
        }

        if (toUpdate == true) {
            this.setActive();
            return;
        }

        this.setInactive();
    }

}
