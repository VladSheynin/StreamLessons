package ru.vsh.fisher_travel_trophies.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
import ru.vsh.fisher_travel_trophies.model.enums.CatchStatus;
import ru.vsh.fisher_travel_trophies.model.people.GuestProfile;
import ru.vsh.fisher_travel_trophies.model.people.User;

import java.time.LocalDateTime;

@Entity
@Table(name = "catch")
@Getter
@Setter
public class Catch extends BaseEntity {
    @ManyToOne
    @JoinColumn(name = "owner_id", nullable = false)
    private User owner;

    @NonNull
    @ManyToOne
    @JoinColumn(name = "fish_type_id", nullable = false)
    private FishType fishType;

    @ManyToOne
    @JoinColumn(name = "place_id")
    private FishingPlace catchPlace;

    @NonNull
    @Column(name = "caught_at", nullable = false)
    private LocalDateTime caughtAt;

    @Column(name = "weight_kg")
    private Long weightKg;
    @Column(name = "length_cm")
    private Long lengthCm;

    //Статус: отпущена, сошла, забрана
    @Enumerated(EnumType.STRING)
    private CatchStatus status;

    @NonNull
    @ManyToOne
    @JoinColumn(name = "trip_id")
    private FishingTrip trip;

    @Column(name = "short_note")
    private String shortNote;
    @Embedded
    private Conditions condition;
    @ManyToOne
    @JoinColumn(name = "guest_id")
    private GuestProfile guestProfile;
}
