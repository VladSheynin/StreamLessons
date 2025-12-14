package ru.vsh.fisher_travel_trophies.model.people;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.vsh.fisher_travel_trophies.model.BaseEntity;
import ru.vsh.fisher_travel_trophies.model.enums.Role;

@Entity
@Table(name = "user")
@Getter
@Setter
@NoArgsConstructor
public class User extends BaseEntity {
    @Column(nullable = false)
    private String email;
    @Column(nullable = false)
    private String password;
    @Column(name = "display_name")
    private String displayName;
    @Enumerated(EnumType.STRING)
    private Role role;

    @OneToOne(mappedBy = "user" )
    private GuestProfile guestProfile;

    @OneToOne(mappedBy = "user" )
    private GuideProfile guideProfile;
}
