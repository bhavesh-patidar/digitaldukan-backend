package com.digitaldukan.digitaldukan.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class UpdateShopRequest {

    @NotBlank(message = "Shop name is required")
    @Size(min = 3, max = 100)
    private String name;

    @NotBlank(message = "Owner name is required")
    @Size(min = 3, max = 100)
    private String ownerName;

    @NotNull(message = "Active status is required")
    private Boolean active;

    // ✅ getters & setters

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }
}