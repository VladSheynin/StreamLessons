package ru.vsh.fisher_travel_trophies.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import ru.vsh.fisher_travel_trophies.model.people.User;

@Entity
@Setter
@Getter
public class MediaItem extends BaseEntity {

    @ManyToOne
    @JoinColumn(name = "note_id", nullable = false)
    private Note note;

    @ManyToOne
    @JoinColumn(name = "author_id", nullable = false)
    private User author;

    @Enumerated(EnumType.STRING)
    @Column(name = "media_type", nullable = false)
    private String mediaType;

    //Ключ хранения, например minIO id
    @Column(name = "storage_key", nullable = false)
    private String storageKey;

    //Тип мультимедиа
    @Column(name = "mime_type", nullable = false)
    private String mimeType;
}
