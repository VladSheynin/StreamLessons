package ru.vsh.fisher_travel_trophies.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
import ru.vsh.fisher_travel_trophies.model.enums.TripType;
import ru.vsh.fisher_travel_trophies.model.people.User;

import java.time.LocalDate;

@Entity
@Getter
@Setter
public class FishingTrip extends BaseEntity {
    @ManyToOne
    @JoinColumn(name = "owner_id", nullable = false)
    private User owner;

    @NonNull
    @Enumerated(EnumType.STRING)
    @Column(name = "trip_type", nullable = false)
    private TripType tripType;

    //Человеко-читаемое место (может быть без привязки к географическим координатам)
    private String waterPlaceName;

    //Географическое место
    @ManyToOne
    @JoinColumn(name = "place_id")
    private FishingPlace fishingPlace;

    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @Column(name = "finish_date", nullable = false)
    private LocalDate finishDate;
    @Column(name = "short_note")
    private String shortNote;

    @Embedded
    private Conditions conditions;
}
