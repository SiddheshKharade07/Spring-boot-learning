package com.hnkharade.harshad.TestingApp.repositories;

import com.hnkharade.harshad.TestingApp.entities.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {

    Optional<Book> findByTitle(String title);

    List<Book> findByPublishedDateAfter(LocalDate date);

    @Query("SELECT DISTINCT b FROM Book b JOIN FETCH b.authors")
    List<Book> findAllWithAuthors();

//    @Query("SELECT a.id FROM Book b JOIN b.authors a WHERE b.id = :bookId")
//    List<Long> findAuthorIdsByBookId(@Param("bookId") Long bookId);
}
