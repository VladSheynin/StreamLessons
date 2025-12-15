package ru.vsh.fisher_travel_trophies.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import ru.vsh.fisher_travel_trophies.model.enums.TripType;
import ru.vsh.fisher_travel_trophies.model.people.User;

import java.time.LocalDate;
import java.util.List;

@Entity
@Getter
@Setter
public class FishingTrip extends BaseEntity {

    @ManyToOne
    @JoinColumn(name = "owner_id", nullable = false)
    private User owner;

    @Enumerated(EnumType.STRING)
    @Column(name = "trip_type", nullable = false)
    private TripType tripType;

    private String waterPlaceName;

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

    //список гостей
    @ManyToMany
    @JoinTable(
            name = "trip_participant",
            joinColumns = @JoinColumn(name = "trip_id"),
            inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    private List<User> participants;
}