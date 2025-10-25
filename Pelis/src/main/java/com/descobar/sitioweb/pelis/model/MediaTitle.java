package com.descobar.sitioweb.pelis.model;

import com.descobar.sitioweb.pelis.model.enums.TitleType;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.sql.Timestamp;
import java.time.Instant;
import java.util.List;

@Entity
@Table(name = "media_titles")
public class MediaTitle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long mediaTitleId;

    @NotNull
    @Size(min = 2, max = 150)
    private String titleName;

    @Enumerated(EnumType.STRING)
    @NotNull
    private TitleType titleType;

    @Min(1900)
    @Max(2100)
    private int releaseYear;

    @Size(max = 1000)
    private String synopsis;

    @DecimalMin("0.0")
    @DecimalMax("10.0")
    private Double averageRating;

    @Column(updatable = false)
    private Timestamp createdAt;

    @PrePersist
    public void prePersist() {
        createdAt = Timestamp.from(Instant.now());
    }

    @ManyToMany
    @JoinTable(name = "media_title_genres",
            joinColumns = @JoinColumn(name = "media_title_id"),
            inverseJoinColumns = @JoinColumn(name = "movie_genre_id"),
            uniqueConstraints = @UniqueConstraint(columnNames = {"media_title_id", "movie_genre_id"}))
    private List<MovieGenre> genres;

    @OneToMany(mappedBy = "mediaTitle", cascade = CascadeType.ALL)
    private List<MediaFile> mediaFiles;

    // getters & setters
}
