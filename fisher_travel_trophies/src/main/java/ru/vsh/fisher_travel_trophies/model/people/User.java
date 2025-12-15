package ru.vsh.fisher_travel_trophies.model.people;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.vsh.fisher_travel_trophies.model.BaseEntity;
import ru.vsh.fisher_travel_trophies.model.enums.Role;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
public class User extends BaseEntity {
    //Имя
    @Column(name = "first_name",nullable = false)
    private String firstName;
    //Фамилия
    @Column(name = "last_name",nullable = false)
    private String lastName;

    @Column(nullable = false)
    private String email;

    @Column(name = "phone_number",nullable = true)
    private String phoneNumber;

    @Column(nullable = false)
    private String password;

    @Column(name = "display_name")
    private String displayName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role = Role.ROLE_USER;

    @OneToOne(mappedBy = "user" )
    private GuideProfile guideProfile;
}
