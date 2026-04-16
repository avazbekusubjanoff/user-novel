package com.novel.crud.controller;

import com.novel.crud.model.Novel;
import com.novel.crud.service.NovelService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/novels")
@AllArgsConstructor
@CrossOrigin(origins = "*")
@Tag(name = "Novel Management", description = "APIs for managing novels - Create, Read, Update, Delete operations")
public class NovelController {

    private final NovelService novelService;

    /**
     * Get all novels
     */
    @GetMapping
    @Operation(summary = "Get all novels", description = "Retrieve a list of all novels in the database")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved all novels",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = Novel.class)))
    public ResponseEntity<List<Novel>> getAllNovels() {
        List<Novel> novels = novelService.getAllNovels();
        return ResponseEntity.ok(novels);
    }

    /**
     * Get novel by ID
     */
    @GetMapping("/{id}")
    @Operation(summary = "Get novel by ID", description = "Retrieve a specific novel by its unique identifier")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Novel found",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Novel.class))),
            @ApiResponse(responseCode = "404", description = "Novel not found")
    })
    public ResponseEntity<Novel> getNovelById(
            @Parameter(description = "Novel ID", required = true, example = "1")
            @PathVariable Long id) {
        Optional<Novel> novel = novelService.getNovelById(id);
        return novel.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Create a new novel
     */
    @PostMapping
    @Operation(summary = "Create a new novel", description = "Add a new novel to the database")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Novel created successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Novel.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input data")
    })
    public ResponseEntity<Novel> createNovel(
            @Parameter(description = "Novel object to be created", required = true)
            @RequestBody Novel novel) {
        Novel createdNovel = novelService.createNovel(novel);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdNovel);
    }

    /**
     * Update an existing novel
     */
    @PutMapping("/{id}")
    @Operation(summary = "Update a novel", description = "Update the details of an existing novel")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Novel updated successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Novel.class))),
            @ApiResponse(responseCode = "404", description = "Novel not found"),
            @ApiResponse(responseCode = "400", description = "Invalid input data")
    })
    public ResponseEntity<Novel> updateNovel(
            @Parameter(description = "Novel ID", required = true, example = "1")
            @PathVariable Long id,
            @Parameter(description = "Updated novel object", required = true)
            @RequestBody Novel novelDetails) {
        try {
            Novel updatedNovel = novelService.updateNovel(id, novelDetails);
            return ResponseEntity.ok(updatedNovel);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Delete a novel
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a novel", description = "Delete a novel from the database by its ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Novel deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Novel not found")
    })
    public ResponseEntity<Void> deleteNovel(
            @Parameter(description = "Novel ID", required = true, example = "1")
            @PathVariable Long id) {
        novelService.deleteNovel(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Find novels by author
     */
    @GetMapping("/author/{author}")
    @Operation(summary = "Find novels by author", description = "Search for all novels written by a specific author")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved novels",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = Novel.class)))
    public ResponseEntity<List<Novel>> findByAuthor(
            @Parameter(description = "Author name", required = true, example = "George Orwell")
            @PathVariable String author) {
        List<Novel> novels = novelService.findByAuthor(author);
        return ResponseEntity.ok(novels);
    }

    /**
     * Find novels by genre
     */
    @GetMapping("/genre/{genre}")
    @Operation(summary = "Find novels by genre", description = "Search for all novels in a specific genre")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved novels",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = Novel.class)))
    public ResponseEntity<List<Novel>> findByGenre(
            @Parameter(description = "Genre name", required = true, example = "Science Fiction")
            @PathVariable String genre) {
        List<Novel> novels = novelService.findByGenre(genre);
        return ResponseEntity.ok(novels);
    }

    /**
     * Search novels by title
     */
    @GetMapping("/search")
    @Operation(summary = "Search novels by title", description = "Search for novels by title (case-insensitive partial match)")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved novels",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = Novel.class)))
    public ResponseEntity<List<Novel>> searchByTitle(
            @Parameter(description = "Title to search for", required = true, example = "1984")
            @RequestParam String title) {
        List<Novel> novels = novelService.searchByTitle(title);
        return ResponseEntity.ok(novels);
    }

}
