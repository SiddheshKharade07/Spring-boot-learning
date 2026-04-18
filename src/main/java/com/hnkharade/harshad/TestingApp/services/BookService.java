package com.hnkharade.harshad.TestingApp.services;

import com.hnkharade.harshad.TestingApp.dto.BookDto;
import com.hnkharade.harshad.TestingApp.entities.Author;
import com.hnkharade.harshad.TestingApp.entities.Book;
import com.hnkharade.harshad.TestingApp.exceptions.ResourceNotFoundException;
import com.hnkharade.harshad.TestingApp.repositories.AuthorRepository;
import com.hnkharade.harshad.TestingApp.repositories.BookRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final ModelMapper modelMapper;

    public BookDto  createNewBook(BookDto bookDto) {

        BookDto savedBook = null;
            List<Author> authorList = authorRepository.findAllById(bookDto.getAuthorIds());
            Set<Author> authors = new HashSet<>(authorList);

            if (authors.size() != bookDto.getAuthorIds().size()) {
                throw new RuntimeException("some authors not found");
            }

            Book book = Book.builder()
                    .authors(authors)
                    .title(bookDto.getTitle())
                    .price(bookDto.getPrice())
                    .publishedDate(bookDto.getPublishedDate())
                    .isbn(bookDto.getIsbn())
                    .build();

            // maintain both sides
            authors.forEach(author -> author.getBooks().add(book));

            Book savedEntity = bookRepository.save(book);

            // map to DTO
            savedBook = modelMapper.map(savedEntity, BookDto.class);

            // manually set authorIds
            Set<Long> authorIds = book.getAuthors().stream()
                    .map(author -> author.getId())
                    .collect(Collectors.toSet());

            savedBook.setAuthorIds(authorIds);


        return savedBook;
    }

    public List<BookDto> getAllBooks() {
        List<Book> books = bookRepository.findAllWithAuthors();
        List<BookDto> bookDtos = books.stream()
                .map(book -> {
                    BookDto dto = modelMapper.map(book, BookDto.class);

                    Set<Long> authorIds = book.getAuthors().stream()
                            .map(author -> author.getId())
                            .collect(Collectors.toSet());

                    dto.setAuthorIds(authorIds);

                    return dto;
                })
                .collect(Collectors.toList());

        return bookDtos;
    }

    public BookDto getBookById(Long id) {
        Book book = bookRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("book with id " + id + " does not exists"));

        BookDto bookDto = modelMapper.map(book, BookDto.class);
        Set<Long> authorIds = book.getAuthors().stream()
                .map(author -> author.getId())
                .collect(Collectors.toSet());

        bookDto.setAuthorIds(authorIds);
        return bookDto;
    }

    public BookDto getBookByTitle(String title) {
        Book book = bookRepository.findByTitle(title).orElseThrow(() -> new ResourceNotFoundException("book with title " + title + " not found"));
        BookDto bookDto = modelMapper.map(book, BookDto.class);

        Set<Long> authorIds = book.getAuthors().stream()
                .map(author -> author.getId())
                .collect(Collectors.toSet());

        bookDto.setAuthorIds(authorIds);

        return bookDto;
    }

    public List<BookDto> getBooksByAuthor(Long id) {
        Author author = authorRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("author with id " + id + " does not exists"));
        List<BookDto> books = author.getBooks().stream()
                .map(book -> {
                    BookDto dto = modelMapper.map(book, BookDto.class);

                    Set<Long> authorIds = book.getAuthors().stream()
                            .map(auth -> auth.getId())
                            .collect(Collectors.toSet());

                    dto.setAuthorIds(authorIds);

                    return dto;
                })
                .collect(Collectors.toList());

        return books;
    }

    public List<BookDto> findBooksPublishedAfterSpecificDate(LocalDate date) {
        List<Book> books = bookRepository.findByPublishedDateAfter(date);

        if(books.isEmpty()) {
            throw new ResourceNotFoundException("books after published date " + date + " not found");
        }

        List<BookDto> bookDtos = books.stream()
                .map(book -> {
                    BookDto dto = modelMapper.map(book, BookDto.class);
                    Set<Long> authorIds = book.getAuthors().stream()
                                    .map(author -> author.getId())
                                    .collect(Collectors.toSet());
                    dto.setAuthorIds(authorIds);

                    return dto;
                })
                .collect(Collectors.toList());

        return bookDtos;
    }

    @Transactional
    public BookDto updateBookById(BookDto bookDto, Long id) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("book with id " + id + " does not found"));

        // Remove old relations safely
        for (Author author : new HashSet<>(book.getAuthors())) {
            author.getBooks().remove(book);
        }
        book.getAuthors().clear();

        // Fetch new authors
        List<Author> authorList = authorRepository.findAllById(bookDto.getAuthorIds());

        if (authorList.size() != bookDto.getAuthorIds().size()) {
            throw new RuntimeException("Some author IDs are invalid");
        }

        // Add new relations
        for (Author author : authorList) {
            book.getAuthors().add(author);
            author.getBooks().add(book);
        }

        // Update fields
        book.setTitle(bookDto.getTitle());
        book.setPrice(bookDto.getPrice());
        book.setIsbn(bookDto.getIsbn());
        book.setPublishedDate(bookDto.getPublishedDate());

        // Save
        Book saved = bookRepository.save(book);

        // Map manually
        BookDto dto = modelMapper.map(saved, BookDto.class);

        // Set authorIds WITHOUT extra query
        dto.setAuthorIds(
                saved.getAuthors()
                        .stream()
                        .map(Author::getId)
                        .collect(Collectors.toSet())
        );

        return dto;
    }
}
