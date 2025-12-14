package ru.vsh.fisher_travel_trophies.model.enums;

import lombok.Getter;

@Getter
public enum Role {
    ROLE_USER("USER"),
    ROLE_GUIDE("GUIDE"),
    ROLE_ADMIN("ADMIN");

    Role(String description) {
    }

}
