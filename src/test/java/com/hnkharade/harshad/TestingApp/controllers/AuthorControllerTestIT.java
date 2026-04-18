package com.hnkharade.harshad.TestingApp.controllers;

import com.hnkharade.harshad.TestingApp.dto.AuthorDto;
import com.hnkharade.harshad.TestingApp.dto.BookDto;
import com.hnkharade.harshad.TestingApp.entities.Author;
import com.hnkharade.harshad.TestingApp.entities.Book;
import com.hnkharade.harshad.TestingApp.repositories.AuthorRepository;
import com.hnkharade.harshad.TestingApp.repositories.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDate;
import java.util.HashSet;

import static org.assertj.core.api.Assertions.assertThat;

public class AuthorControllerTestIT extends AbstractIntegrationTest {

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private BookRepository bookRepository;

    private Author testAuthor;
    private AuthorDto testAuthorDto;

    private Book testBook;
    private BookDto testBookDto;

    @BeforeEach
    void setup() {
        testAuthor = Author.builder()
                .name("James Clear")
                .email("james@example.com")
                .books(new HashSet<>())
                .build();

        testAuthorDto = AuthorDto.builder()
                .name("James Clear")
                .email("james@example.com")
                .build();

        testBook = Book.builder()
                .title("atomic habit")
                .authors(new HashSet<>())
                .price(500.0)
                .publishedDate(LocalDate.of(2020, 9, 29))
                .isbn(123456789L)
                .build();

        testBookDto = BookDto.builder()
                .title("atomic habit")
                .authorIds(new HashSet<>())
                .price(500.0)
                .publishedDate(LocalDate.of(2020, 9, 29))
                .isbn(123456789L)
                .build();

        bookRepository.deleteAll();
        authorRepository.deleteAll();
    }

    @Test
    void testCreateNewAuthor_WhenValidAuthor_ThenCreateNewAuthor() {
        webTestClient.post()
                .uri("/authors")
                .bodyValue(testAuthorDto)
                .exchange()
                .expectStatus().isCreated()
                .expectBody(AuthorDto.class)
                .value(authorDto -> {
                    assertThat(authorDto.getEmail()).isEqualTo(testAuthorDto.getEmail());
                    assertThat(authorDto.getName()).isEqualTo(testAuthorDto.getName());
                });
    }

    @Test
    void testCreateNewAuthor_WhenAuthorAlreadyExists_ThenThrowException() {
        authorRepository.save(testAuthor);
        webTestClient.post()
                .uri("/authors")
                .bodyValue(testAuthorDto)
                .exchange()
                .expectStatus().is5xxServerError();
    }

    @Test
    void testGetAuthorById_Success () {
        Author savedAuthor = authorRepository.save(testAuthor);
        webTestClient.get()
                .uri("/authors/{id}", savedAuthor.getId())
                .exchange()
                .expectStatus().isOk()
                .expectBody(AuthorDto.class)
                .value(authorDto -> {
                    assertThat(authorDto.getId()).isEqualTo(savedAuthor.getId());
                    assertThat(authorDto).isNotNull();
                });
    }

    @Test
    void testGetAuthorById_Failure() {
        webTestClient.get()
                .uri("/authors/{id}", 1L)
                .exchange()
                .expectStatus().isNotFound();
    }

    @Test
    void testGetAuthorByName_Success() {
        authorRepository.save(testAuthor);
        webTestClient.get()
                .uri(uriBuilder ->
                    uriBuilder.path("/authors/name")
                            .queryParam("name", "James Clear")
                            .build())
                .exchange()
                .expectStatus().isOk()
                .expectBody(AuthorDto.class)
                .value(authorDto -> {
                    assertThat(authorDto).isNotNull();
                    assertThat(authorDto.getName()).isEqualTo("James Clear");
                });
    }

    @Test
    void testGetAuthorByName_Failure() {
        webTestClient.get()
                .uri("/author/name", "James Clear")
                .exchange()
                .expectStatus().isNotFound();
    }

    @Test
    void testGetAllAuthors_Success() {
        authorRepository.save(testAuthor);
        webTestClient.get()
                .uri("/authors")
                .exchange()
                .expectStatus().isOk()
                .expectBodyList(AuthorDto.class)
                .value(authorDtoList -> {
                    assertThat(authorDtoList).isNotEmpty();
                });
    }

    @Test
    void testGetAllAuthors_WhenNoAuthorsExists_ThenReturnEmptyAuthorsList() {
        webTestClient.get()
                .uri("/authors")
                .exchange()
                .expectStatus().isOk()
                .expectBodyList(AuthorDto.class)
                .value(authorDtos -> {
                    assertThat(authorDtos).isEmpty();
                });
    }

    @Test
    void testUpdateAuthorById_WhenAuthorExists_ThenUpdateAuthor() {
        Author savedAuthor = authorRepository.save(testAuthor);
        testAuthorDto.setName("J. K. Rowling");
        webTestClient.put()
                .uri("/authors/{id}", savedAuthor.getId())
                .bodyValue(testAuthorDto)
                .exchange()
                .expectStatus().isOk()
                .expectBody(AuthorDto.class)
                .value(authorDto -> {
                    assertThat(authorDto.getName()).isEqualTo(testAuthorDto.getName());
                });
    }

    @Test
    void testUpdateAuthorById_WhenAuthorDoesNotExists_ThenThrowException() {
        webTestClient.put()
                .uri("/author/{id}", 1L)
                .exchange()
                .expectStatus().isNotFound();
    }

    @Test
    void testDeleteAuthorById_WhenAuthorExists_ThenDeleteAuthor() {
        Author savedAuthor = authorRepository.save(testAuthor);
        Book savedBook = bookRepository.save(testBook);
        savedAuthor.getBooks().add(savedBook);
        savedBook.getAuthors().add(savedAuthor);
        bookRepository.save(savedBook);

        webTestClient.delete()
                .uri("/authors/{id}", savedAuthor.getId())
                .exchange()
                .expectStatus().isOk();
    }


    @Test
    void testDeleteAuthorById_WhenAuthorDoesNotExists_ThenThrowException() {
        webTestClient.delete()
                .uri("/authors{id}", 1L)
                .exchange()
                .expectStatus().isNotFound();
        }
    }
