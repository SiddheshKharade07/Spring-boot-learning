package com.hnkharade.harshad.TestingApp.repositories;

import com.hnkharade.harshad.TestingApp.TestContainerConfiguration;
import com.hnkharade.harshad.TestingApp.entities.Author;
import com.hnkharade.harshad.TestingApp.entities.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@Import(TestContainerConfiguration.class)
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class BookRepositoryTest {

   @Autowired
   private BookRepository bookRepository;

   @Autowired
   private AuthorRepository authorRepository;

   private Book testBook;
   private Author testAuthor;

   @BeforeEach
    void setup() {
       testAuthor = Author.builder()
               .name("J. K. Rowling")
               .email("jkrowls@exampl.com")
               .build();


       testBook = Book.builder()
               .title("Harry Potter")
               .isbn(123456789L)
               .price(500.0)
               .publishedDate(LocalDate.of(2020, 5, 11))
               .authors(Set.of(testAuthor))
               .build();
   }

   @Test
    void testFindByTitle_WhenBookExists_ThenReturnBook() {
//       arrange
       authorRepository.save(testAuthor);
       bookRepository.save(testBook);

//       act
       Optional<Book> book = bookRepository.findByTitle(testBook.getTitle());

//       assert
       assertThat(book).isNotNull();
       assertThat(book.get().getIsbn()).isEqualTo(testBook.getIsbn());
       assertThat(book.get().getAuthors()).isEqualTo(testBook.getAuthors());
       assertThat(book.get().getPrice()).isEqualTo(testBook.getPrice());
   }

   @Test
    void testFindByTitle_WhenBookDoesNotExists_ThenThrowError() {
//       Given
       String title = "harry potter";

//       act
       Optional<Book> book = bookRepository.findByTitle(title);

//       assert
       assertThat(book).isEmpty();
   }

   @Test
    void testFindALlWithAuthors_WhenBooksExists_ThenReturnListOfBooks() {
//       arrange
       authorRepository.save(testAuthor);
       bookRepository.save(testBook);

//       act
       List<Book> books = bookRepository.findAllWithAuthors();

//       assert
       assertThat(books).isNotEmpty();
       assertThat(books).isNotNull();

   }

   @Test
    void testFindAllWithAuthors_WhenBooksDoesNotExists_ThenReturnEmptyBooksList() {
//    arrange and act
       List<Book> books = bookRepository.findAllWithAuthors();

//       assert
       assertThat(books).isEmpty();
       assertThat(books).isNotNull();
   }

   @Test
    void testFindByPublisherDateAfter_WhenValidBooksExists_ThenReturnBooksList() {
//       arrange
       authorRepository.save(testAuthor);
       bookRepository.save(testBook);
       LocalDate date = LocalDate.of(2018, 5, 11);

//       act
       List<Book> books = bookRepository.findByPublishedDateAfter(date);

//       assert
       assertThat(books).isNotEmpty();
       assertThat(books.getFirst().getPublishedDate()).isAfter(date);
   }

   @Test
    void testFindByPublisherDateAfter_WhereNoValidBooksExists_ThenReturnEmptyBooksList() {
//       Given
       LocalDate date = LocalDate.of(2018, 5, 11);

//       act
       List<Book> books = bookRepository.findByPublishedDateAfter(date);

//       assert
       assertThat(books).isEmpty();

   }
}
