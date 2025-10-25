package com.descobar.sitioweb.pelis.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "movie_genres")
public class MovieGenre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long movieGenreId;

    @NotNull
    @Size(min = 3, max = 50)
    @Column(unique = true)
    private String genreName;

    // getters & setters
}

