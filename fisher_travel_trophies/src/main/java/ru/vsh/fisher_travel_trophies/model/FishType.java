package ru.vsh.fisher_travel_trophies.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.vsh.fisher_travel_trophies.model.enums.FishCategory;

@Entity
@Setter
@Getter
@NoArgsConstructor
public class FishType extends BaseEntity{

    @Column(name = "name_russian", nullable = false)
    private String nameRussian;
    @Column(name = "latin_name")
    private String nameLatin;

    @Enumerated(EnumType.STRING)
    @Column(name = "category",nullable = false)
    private FishCategory category;
}
