package com.novel.crud.service;

import com.novel.crud.model.Novel;
import com.novel.crud.repository.NovelRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class NovelService {

    private final NovelRepository novelRepository;

    /**
     * Get all novels
     */
    public List<Novel> getAllNovels() {
        return novelRepository.findAll();
    }

    /**
     * Get novel by ID
     */
    public Optional<Novel> getNovelById(Long id) {
        return novelRepository.findById(id);
    }

    /**
     * Create a new novel
     */
    public Novel createNovel(Novel novel) {
        return novelRepository.save(novel);
    }

    /**
     * Update an existing novel
     */
    public Novel updateNovel(Long id, Novel novelDetails) {
        return novelRepository.findById(id).map(novel -> {
            novel.setTitle(novelDetails.getTitle());
            novel.setAuthor(novelDetails.getAuthor());
            novel.setDescription(novelDetails.getDescription());
            novel.setGenre(novelDetails.getGenre());
            novel.setPublicationDate(novelDetails.getPublicationDate());
            novel.setPages(novelDetails.getPages());
            novel.setIsbn(novelDetails.getIsbn());
            novel.setRating(novelDetails.getRating());
            return novelRepository.save(novel);
        }).orElseThrow(() -> new RuntimeException("Novel not found with id: " + id));
    }

    /**
     * Delete a novel
     */
    public void deleteNovel(Long id) {
        novelRepository.deleteById(id);
    }

    /**
     * Find novels by author
     */
    public List<Novel> findByAuthor(String author) {
        return novelRepository.findByAuthor(author);
    }

    /**
     * Find novels by genre
     */
    public List<Novel> findByGenre(String genre) {
        return novelRepository.findByGenre(genre);
    }

    /**
     * Search novels by title
     */
    public List<Novel> searchByTitle(String title) {
        return novelRepository.findByTitleContainingIgnoreCase(title);
    }

}
