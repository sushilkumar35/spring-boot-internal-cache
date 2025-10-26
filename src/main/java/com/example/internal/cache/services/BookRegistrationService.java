package com.example.internal.cache.services;

import com.example.internal.cache.entity.BookDetails;
import com.example.internal.cache.registry.BookRegistrationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BookRegistrationService {

    private final BookRegistrationRepository bookDetailsRepository;

    @Autowired
    public BookRegistrationService(BookRegistrationRepository bookDetailsRepository) {
        this.bookDetailsRepository = bookDetailsRepository;
    }

    /**
     * Adds a new book to the repository.
     */
    public BookDetails addBookDetails(BookDetails bookDetails) {
        return bookDetailsRepository.save(bookDetails);
    }

    /**
     * Retrieves book details from cache or database.
     */
    @Cacheable(value = "bookDetailsCache", key = "#id")
    public Optional<BookDetails> getBookDetails(Integer id) {
        return bookDetailsRepository.findById(id);
    }

    /**
     * Updates book details and refreshes the cache.
     */
    @CachePut(value = "bookDetailsCache", key = "#bookDetails.id")
    public BookDetails updateBookDetails(BookDetails bookDetails) {
        return bookDetailsRepository.save(bookDetails);
    }

    /**
     * Deletes book details and evicts the cache entry.
     */
    @CacheEvict(value = "bookDetailsCache", key = "#id")
    public void deleteBookDetails(Integer id) {
        bookDetailsRepository.deleteById(id);
    }
}