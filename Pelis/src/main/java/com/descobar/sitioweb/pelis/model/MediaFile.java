package com.descobar.sitioweb.pelis.model;

import com.descobar.sitioweb.pelis.model.enums.FileType;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.sql.Timestamp;
import java.time.Instant;

@Entity
@Table(name = "media_files")
public class MediaFile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long mediaFileId;

    @ManyToOne
    @JoinColumn(name = "media_title_id", nullable = false)
    private MediaTitle mediaTitle;

    @Enumerated(EnumType.STRING)
    @NotNull
    private FileType fileType;

    @NotNull
    private String fileUrl;

    private String eTag;
    private String contentType;
    private Long sizeBytes;

    @Column(updatable = false)
    private Timestamp uploadedAt;

    private String uploadedBy;

    @PrePersist
    public void prePersist() {
        uploadedAt = Timestamp.from(Instant.now());
    }

    // getters & setters
}
