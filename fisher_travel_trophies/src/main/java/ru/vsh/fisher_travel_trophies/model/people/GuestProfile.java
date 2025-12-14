package ru.vsh.fisher_travel_trophies.model.people;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.Setter;
import ru.vsh.fisher_travel_trophies.model.BaseEntity;
import ru.vsh.fisher_travel_trophies.model.MediaItem;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class GuestProfile extends BaseEntity {
    @NonNull
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "full_name")
    private String fullName;

    @Column(name = "contact_email")
    private String contactEmail;

    @Column(name = "contact_phone")
    private String contactPhone;
    @Column(name = "about_me")
    private String aboutMe;
    @OneToOne
    @JoinColumn(name = "photo_media_id")
    private MediaItem photo;
}
