package com.library.question1_library_api.controller;

import com.library.question1_library_api.model.Book;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * REST Controller for Library Book Management
 * Handles all book-related API endpoints
 */
@RestController
@RequestMapping("/api/books")
public class BookController {

    // In-memory storage for books
    private List<Book> books = new ArrayList<>();
    private Long nextId = 1L;

    // Constructor - Initialize with sample data
    public BookController() {
        books.add(new Book(nextId++, "Clean Code", "Robert Martin", "978-0132350884", 2008));
        books.add(new Book(nextId++, "Effective Java", "Joshua Bloch", "978-0134685991", 2018));
        books.add(new Book(nextId++, "Head First Design Patterns", "Eric Freeman", "978-0596007126", 2004));
    }

    /**
     * GET /api/books - Get all books
     * @return List of all books
     */
    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks() {
        return ResponseEntity.ok(books);
    }

    /**
     * GET /api/books/{id} - Get a specific book by ID
     * @param id Book ID
     * @return Book object or 404 if not found
     */
    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {
        Optional<Book> book = books.stream()
                .filter(b -> b.getId().equals(id))
                .findFirst();
        
        return book.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * GET /api/books/search?title={title} - Search books by title
     * @param title Title to search for (partial match)
     * @return List of matching books
     */
    @GetMapping("/search")
    public ResponseEntity<List<Book>> searchBooksByTitle(@RequestParam String title) {
        List<Book> matchingBooks = books.stream()
                .filter(b -> b.getTitle().toLowerCase().contains(title.toLowerCase()))
                .toList();
        
        return ResponseEntity.ok(matchingBooks);
    }

    /**
     * POST /api/books - Add a new book
     * @param book Book object from request body
     * @return Created book with 201 status
     */
    @PostMapping
    public ResponseEntity<Book> addBook(@RequestBody Book book) {
        book.setId(nextId++);
        books.add(book);
        return ResponseEntity.status(HttpStatus.CREATED).body(book);
    }

    /**
     * DELETE /api/books/{id} - Delete a book by ID
     * @param id Book ID to delete
     * @return 204 No Content if successful, 404 if not found
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        boolean removed = books.removeIf(b -> b.getId().equals(id));
        
        if (removed) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}