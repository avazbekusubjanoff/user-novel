package com.novel.crud.model;

import jakarta.persistence.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "novels")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Novel entity representing a book in the database")
public class Novel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Unique identifier of the novel", example = "1")
    private Long id;

    @Column(nullable = false)
    @Schema(description = "Title of the novel", example = "1984", required = true)
    private String title;

    @Column(nullable = false)
    @Schema(description = "Author of the novel", example = "George Orwell", required = true)
    private String author;

    @Column(columnDefinition = "TEXT")
    @Schema(description = "Detailed description or synopsis of the novel", example = "A dystopian novel...")
    private String description;

    @Column(nullable = false)
    @Schema(description = "Genre of the novel", example = "Science Fiction", required = true)
    private String genre;

    @Column(name = "publication_date")
    @Schema(description = "Publication date of the novel", example = "1949-06-08")
    private LocalDate publicationDate;

    @Column
    @Schema(description = "Number of pages in the novel", example = "328")
    private Integer pages;

    @Column(name = "isbn")
    @Schema(description = "ISBN code of the novel", example = "978-0451524935")
    private String isbn;

    @Column(name = "rating")
    @Schema(description = "Rating of the novel (0-5)", example = "4.7")
    private Double rating;

    @Column(name = "created_at", nullable = false, updatable = false)
    @Schema(description = "Date when the novel was added to the database", example = "2024-01-15")
    private LocalDate createdAt;

    @Column(name = "updated_at")
    @Schema(description = "Date when the novel was last updated", example = "2024-01-20")
    private LocalDate updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDate.now();
        updatedAt = LocalDate.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDate.now();
    }
}
