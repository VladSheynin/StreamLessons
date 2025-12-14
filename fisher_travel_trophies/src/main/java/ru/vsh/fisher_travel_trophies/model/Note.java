package ru.vsh.fisher_travel_trophies.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
import ru.vsh.fisher_travel_trophies.model.enums.NoteType;
import ru.vsh.fisher_travel_trophies.model.people.User;

import java.util.List;

@Entity
@Getter
@Setter
public class Note extends BaseEntity {
    @NonNull
    @ManyToOne
    @JoinColumn(name = "owner_id", nullable = false)
    private User owner;

    @ManyToOne
    @JoinColumn(name = "trip_id")
    private FishingTrip trip;

    @Enumerated(EnumType.STRING)
    private NoteType type;

    private String title;

    private String body;

    @OneToMany(mappedBy = "note")
    private List<MediaItem> mediaItems;
}
