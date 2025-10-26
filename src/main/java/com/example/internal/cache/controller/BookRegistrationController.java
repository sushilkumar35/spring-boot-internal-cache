package com.example.internal.cache.controller;

import com.example.internal.cache.entity.BookDetails;
import com.example.internal.cache.services.BookRegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/book/v1")
public class BookRegistrationController {

    private final BookRegistrationService bookDetailsService;

    @Autowired
    public BookRegistrationController(BookRegistrationService bookDetailsService) {
        this.bookDetailsService = bookDetailsService;
    }

    /**
     * Adds a new book to the database.
     * Endpoint: POST /book/v1/addBookDetails
     */
    @PostMapping("/addBookDetails")
    public ResponseEntity<BookDetails> addBookDetails(@RequestBody BookDetails bookDetails) {
        BookDetails savedBookDetails = bookDetailsService.addBookDetails(bookDetails);
        return (savedBookDetails != null)
                ? ResponseEntity.ok(savedBookDetails)
                : ResponseEntity.notFound().build();
    }

    /**
     * Retrieves book details by ID.
     * Endpoint: GET /book/v1/getBookDetails/{id}
     */
    @GetMapping("/getBookDetails/{id}")
    public ResponseEntity<Optional<BookDetails>> getBookDetails(@PathVariable("id") Integer id) {
        Optional<BookDetails> bookDetails = bookDetailsService.getBookDetails(id);
        return bookDetails.isPresent()
                ? ResponseEntity.ok(bookDetails)
                : ResponseEntity.notFound().build();
    }

    /**
     * Updates book details if the record exists.
     * Endpoint: PUT /book/v1/updateBookDetails
     */
    @PutMapping("/updateBookDetails")
    public ResponseEntity<BookDetails> updateBookDetails(@RequestBody BookDetails bookDetails) {
        Optional<BookDetails> existingBookDetails = bookDetailsService.getBookDetails(bookDetails.getId());
        return existingBookDetails.isPresent()
                ? ResponseEntity.ok(bookDetailsService.updateBookDetails(bookDetails))
                : ResponseEntity.notFound().build();
    }

    /**
     * Deletes book details by ID.
     * Endpoint: DELETE /book/v1/deleteBookDetails/{id}
     */
    @DeleteMapping("/deleteBookDetails/{id}")
    public ResponseEntity<String> deleteBookDetails(@PathVariable("id") Integer id) {
        Optional<BookDetails> existingBookDetails = bookDetailsService.getBookDetails(id);
        return existingBookDetails.isPresent()
                ? ResponseEntity.ok("Record deleted successfully from DB.")
                : ResponseEntity.ok("Record does not exist in DB.");
    }
}