package com.hnkharade.harshad.TestingApp.controllers;

import com.hnkharade.harshad.TestingApp.dto.AuthorDto;
import com.hnkharade.harshad.TestingApp.services.AuthorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/authors")
@RequiredArgsConstructor
public class AuthorController {

    private final AuthorService authorService;

    @PostMapping
    public ResponseEntity<AuthorDto> createNewAuthor(@RequestBody AuthorDto authorDto) {
        AuthorDto author = authorService.createNewAuthor(authorDto);
        return new ResponseEntity<>(author, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AuthorDto> getAuthorById(@PathVariable Long id) {
        AuthorDto authorDto = authorService.getAuthorById(id);
        return ResponseEntity.ok(authorDto);
    }

    @GetMapping
    public ResponseEntity<List<AuthorDto>> getAllAuthors() {
        List<AuthorDto> authors = authorService.getAllAuthors();
        return ResponseEntity.ok(authors);
    }

    @GetMapping("/name")
    public ResponseEntity<AuthorDto> getAuthorByName(@RequestParam String name) {
        AuthorDto author = authorService.getAuthorByName(name);
        return ResponseEntity.ok(author);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AuthorDto> updateAuthorById(@PathVariable Long id, @RequestBody @Valid AuthorDto authorDto) {
        return ResponseEntity.ok(authorService.updateAuthorById(id, authorDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> deleteAuthorById(@PathVariable Long id) {
        return ResponseEntity.ok(authorService.deleteAuthorById(id));
    }
}
