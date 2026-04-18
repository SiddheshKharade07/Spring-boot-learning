package com.hnkharade.harshad.TestingApp.controllers;

import com.hnkharade.harshad.TestingApp.dto.BookDto;
import com.hnkharade.harshad.TestingApp.services.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    @PostMapping
    public ResponseEntity<BookDto> createNewBook(@Valid @RequestBody BookDto bookDto) {
        return new ResponseEntity<>(bookService.createNewBook(bookDto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookDto> getBookById(@PathVariable Long id) {
        return ResponseEntity.ok(bookService.getBookById(id));
    }

    @GetMapping
    public ResponseEntity<List<BookDto>> getAllBooks() {
        return ResponseEntity.ok(bookService.getAllBooks());
    }

    @GetMapping("/title")
    public ResponseEntity<BookDto> getBookByTitle(@RequestParam String title) {
        return ResponseEntity.ok(bookService.getBookByTitle(title));
    }

    @GetMapping("/author/{authorId}")
    public ResponseEntity<List<BookDto>> getBooksByAuthor(@PathVariable Long authorId) {
        return ResponseEntity.ok(bookService.getBooksByAuthor(authorId));
    }

    @GetMapping("/published")
    public ResponseEntity<List<BookDto>> getBooksPublishedAfter(@RequestParam LocalDate date) {
        return ResponseEntity.ok(bookService.findBooksPublishedAfterSpecificDate(date));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookDto> updateBookById(@RequestBody BookDto bookDto, @PathVariable Long id) {
        return ResponseEntity.ok(bookService.updateBookById(bookDto, id));
    }
}
