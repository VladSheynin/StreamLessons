package ru.vsh.fisher_travel_trophies.model.people;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.Setter;
import ru.vsh.fisher_travel_trophies.model.BaseEntity;
import ru.vsh.fisher_travel_trophies.model.FishType;
import ru.vsh.fisher_travel_trophies.model.enums.FishingStyle;
import ru.vsh.fisher_travel_trophies.model.enums.Language;

import java.util.List;

@Entity
@Setter
@Getter
@NoArgsConstructor
public class GuideProfile extends BaseEntity {
    @NonNull
    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    //Регион рыбалки гида
    @Column(name = "base_location")
    private String baseLocation;

    //Стаж рыбалки
    @Column(name = "experience_years")
    private Integer experienceYears;

    @ElementCollection(targetClass = FishingStyle.class)
    @CollectionTable(name = "guide_fishing_styles", joinColumns = @JoinColumn(name = "guide_id"))
    @Enumerated(EnumType.STRING)
    @Column(name = "style")
    private List<FishingStyle> fishingStyles;

    @ManyToMany
    @JoinTable(name = "guide_target_fish",
            joinColumns = @JoinColumn(name = "guide_id"),
            inverseJoinColumns = @JoinColumn(name = "fish_type_id"))
    private List<FishType> targetFishes;

    @Column(name = "has_boat")
    private Boolean hasBoat;

    //ToDo: Перевести в класс Boat
    private String boatModel;

    private Integer maxGuestPerTrip;

    @ElementCollection(targetClass = Language.class)
    @CollectionTable(name = "guide_languages",
            joinColumns = @JoinColumn(name = "guide_id"))
    @Enumerated(EnumType.STRING)
    @Column(name = "language")
    private List<Language> languages;

    //Описание гида или сервиса
    private String aboutGuide;

    //Показывать публичный ли профиль
    @Column(name = "is_public")
    private Boolean publicProfile;

    //boat_length_m, boat_engine_hp – опционально
    //Рейтинг гида
    private Long rating;
}
