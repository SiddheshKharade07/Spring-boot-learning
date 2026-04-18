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

public class BookControllerTestIT extends AbstractIntegrationTest {

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private BookRepository bookRepository;

    private Book testBook;
    private BookDto testBookDto;

    private Author testAuthor;
    private AuthorDto testAuthorDto;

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
                .price(500.0)
                .isbn(123456789L)
                .publishedDate(LocalDate.of(2020, 9, 29))
                .authors(new HashSet<>())
                .build();

        testBookDto = BookDto.builder()
                .title("atomic habit")
                .price(500.0)
                .isbn(123456789L)
                .publishedDate(LocalDate.of(2020, 9, 29))
                .authorIds(new HashSet<>())
                .build();

        bookRepository.deleteAll();
        authorRepository.deleteAll();
    }

    @Test
    void testCreateNewBook_WhenValidBook_ThenCreateNewBook() {
        Author author = authorRepository.save(testAuthor);
        testBookDto.getAuthorIds().add(author.getId());
        webTestClient.post()
                .uri("/books")
                .bodyValue(testBookDto)
                .exchange()
                .expectStatus().isCreated()
                .expectBody(BookDto.class)
                .value(bookDto -> {
                    assertThat(bookDto.getTitle()).isEqualTo(testBookDto.getTitle());
                    assertThat(bookDto.getPrice()).isEqualTo(testBookDto.getPrice());
                    assertThat(bookDto.getIsbn()).isEqualTo(testBookDto.getIsbn());
                    assertThat(bookDto.getPublishedDate()).isEqualTo(testBookDto.getPublishedDate());
                });
    }

    @Test
    void testCreateNewBook_WhenAuthorDoesNotExists_ThenThrowException() {
        testBookDto.getAuthorIds().add(1L);
        webTestClient.post()
                .uri("/books")
                .bodyValue(testBookDto)
                .exchange()
                .expectStatus().is5xxServerError();
    }

    @Test
    void testGetBookById_WhenBookExists_ThenReturnBook() {
        Author savedAuthor = authorRepository.save(testAuthor);
        Book savedBook = bookRepository.save(testBook);
        savedAuthor.getBooks().add(savedBook);
        savedBook.getAuthors().add(savedAuthor);
        bookRepository.save(savedBook);

        webTestClient.get()
                .uri("books/{id}", savedBook.getId())
                .exchange()
                .expectStatus().isOk()
                .expectBody(BookDto.class)
                .value(bookDto -> {
                    assertThat(bookDto).isNotNull();
                    assertThat(bookDto.getId()).isEqualTo(savedBook.getId());
                    assertThat(bookDto.getTitle()).isEqualTo(savedBook.getTitle());
                    assertThat(bookDto.getIsbn()).isEqualTo(savedBook.getIsbn());
                    assertThat(bookDto.getPrice()).isEqualTo(savedBook.getPrice());
                    assertThat(bookDto.getPublishedDate()).isEqualTo(savedBook.getPublishedDate());
                });
    }

    @Test
    void testGetBookById_WhenBookDoesNotExists_ThenThrowException() {
        webTestClient.get()
                .uri("/books/{id}", 1L)
                .exchange()
                .expectStatus().isNotFound();
    }

    @Test
    void testGetBookByTitle_WhenBookExists_ThenReturnBook() {
        Author savedAuthor = authorRepository.save(testAuthor);
        Book savedBook = bookRepository.save(testBook);
        savedAuthor.getBooks().add(savedBook);
        savedBook.getAuthors().add(savedAuthor);
        bookRepository.save(savedBook);

        webTestClient.get()
                .uri(uriBuilder ->
                        uriBuilder.path("books/title")
                                .queryParam("title", savedBook.getTitle())
                                .build()
                )
                .exchange()
                .expectStatus().isOk()
                .expectBody(BookDto.class)
                .value(bookDto -> {
                    assertThat(bookDto).isNotNull();
                    assertThat(bookDto.getId()).isEqualTo(savedBook.getId());
                    assertThat(bookDto.getTitle()).isEqualTo(savedBook.getTitle());
                    assertThat(bookDto.getIsbn()).isEqualTo(savedBook.getIsbn());
                    assertThat(bookDto.getPrice()).isEqualTo(savedBook.getPrice());
                    assertThat(bookDto.getPublishedDate()).isEqualTo(savedBook.getPublishedDate());
                });
    }

    @Test
    void testGetBookByTitle_WhenBookDoesNotExists_ThenThrowException() {
        webTestClient.get()
                .uri(uriBuilder -> uriBuilder.path("books/title")
                        .queryParam("title", "Harry Potter")
                        .build()
                )
                .exchange()
                .expectStatus().isNotFound();
    }

    @Test
    void testGetAllBooks_WhenBooksExists_ThenReturnBooksList() {
        Author savedAuthor = authorRepository.save(testAuthor);
        Book savedBook = bookRepository.save(testBook);
        savedAuthor.getBooks().add(savedBook);
        savedBook.getAuthors().add(savedAuthor);
        bookRepository.save(savedBook);

        webTestClient.get()
                .uri("books")
                .exchange()
                .expectStatus().isOk()
                .expectBodyList(BookDto.class)
                .value(bookDtos -> {
                    assertThat(bookDtos).isNotEmpty();
                });
    }

    @Test
    void testGetAllBooks_WhenBooksDoesNotExists_ThenReturnEmptyList() {
        webTestClient.get()
                .uri("books")
                .exchange()
                .expectStatus().isOk()
                .expectBodyList(BookDto.class)
                .value(bookDtos -> {
                    assertThat(bookDtos).isEmpty();
                });
    }

    @Test
    void testGetBooksByAuthor_WhenAuthorExists_ThenReturnBooksList() {
        Author savedAuthor = authorRepository.save(testAuthor);
        Book savedBook = bookRepository.save(testBook);

        savedBook.getAuthors().add(savedAuthor);
        savedAuthor.getBooks().add(savedBook);

        bookRepository.save(savedBook); // works

        webTestClient.get()
                .uri("/books/author/{authorId}", savedAuthor.getId())
                .exchange()
                .expectStatus().isOk()
                .expectBodyList(BookDto.class)
                .value(bookDtos -> {
                    assertThat(bookDtos).isNotEmpty();
                });
    }

    @Test
    void testGetBooksByAuthor_WhenAuthorDoesNotExists_ThenThrowException() {
        webTestClient.get()
                .uri("books/author/{authorId}", 1L)
                .exchange()
                .expectStatus().isNotFound();
    }

    @Test
    void testUpdateBookById_WhenBookNotExists_ThenUpdateBook() {
        Author savedAuthor = authorRepository.save(testAuthor);
        Book savedBook = bookRepository.save(testBook);
        savedAuthor.getBooks().add(savedBook);
        savedBook.getAuthors().add(savedAuthor);
        bookRepository.save(savedBook);
        testBookDto.setTitle("Harry Potter");

        webTestClient.put()
                .uri("/books/{id}", savedBook.getId())
                .bodyValue(testBookDto)
                .exchange()
                .expectStatus().isOk()
                .expectBody(BookDto.class)
                .value(bookDto -> {
                    assertThat(bookDto).isNotNull();
                    assertThat(bookDto.getId()).isEqualTo(savedBook.getId());
                    assertThat(bookDto.getIsbn()).isEqualTo(testBookDto.getIsbn());
                    assertThat(bookDto.getTitle()).isEqualTo(testBookDto.getTitle());
                    assertThat(bookDto.getPublishedDate()).isEqualTo(testBookDto.getPublishedDate());
                    assertThat(bookDto.getPrice()).isEqualTo(bookDto.getPrice());
                });
    }

    @Test
    void testUpdateBookById_WhenBookDoesNotExists_ThrowException() {
        webTestClient.put()
                .uri("books/{id}", 1L)
                .bodyValue(testBookDto)
                .exchange()
                .expectStatus().isNotFound();
    }

    @Test
    void testGetBooksPublishedAfter_WhenValidBooksExist_ThenReturnBooksList() {
        Author savedAuthor = authorRepository.save(testAuthor);
        Book savedBook = bookRepository.save(testBook);
        savedAuthor.getBooks().add(savedBook);
        savedBook.getAuthors().add(savedAuthor);
        bookRepository.save(savedBook);

        webTestClient.get()
                .uri(uriBuilder -> uriBuilder.path("/books/published")
                        .queryParam("date", LocalDate.of(2020, 1, 1))
                        .build()
                )
                .exchange()
                .expectStatus().isOk()
                .expectBodyList(BookDto.class)
                .value(bookDtos -> {
                    assertThat(bookDtos).isNotEmpty();
                    assertThat(bookDtos.getFirst().getPublishedDate()).isAfter(LocalDate.of(2020, 1, 1));
                });
    }

}