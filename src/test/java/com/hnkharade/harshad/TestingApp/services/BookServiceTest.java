package com.hnkharade.harshad.TestingApp.services;

import com.hnkharade.harshad.TestingApp.TestContainerConfiguration;
import com.hnkharade.harshad.TestingApp.dto.AuthorDto;
import com.hnkharade.harshad.TestingApp.dto.BookDto;
import com.hnkharade.harshad.TestingApp.entities.Author;
import com.hnkharade.harshad.TestingApp.entities.Book;
import com.hnkharade.harshad.TestingApp.exceptions.ResourceNotFoundException;
import com.hnkharade.harshad.TestingApp.repositories.AuthorRepository;
import com.hnkharade.harshad.TestingApp.repositories.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Import;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
@Import(TestContainerConfiguration.class)
public class BookServiceTest {
    @Mock
    private BookRepository bookRepository;

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private BookService bookService;

    @Spy
    private ModelMapper modelMapper;

    private Book mockBook;
    private BookDto mockBookDto;

    private Author mockAuthor;
    private AuthorDto mockAuthorDto;

    @BeforeEach
    void setup() {
        mockAuthor = Author.builder()
                .id(1L)
                .name("J. K. Rowling")
                .email("jkrowls@example.com")
                .books(new HashSet<>())
                .build();

        mockAuthorDto = modelMapper.map(mockAuthor, AuthorDto.class);

        mockBook = Book.builder()
                .id(1L)
                .price(500.0)
                .isbn(123456789L)
                .title("harry potter")
                .authors(new HashSet<>(Set.of(mockAuthor)))
                .publishedDate(LocalDate.of(2020, 9, 11))
                .build();

        mockBookDto = modelMapper.map(mockBook, BookDto.class);
        Set<Long> authorIds = mockBook.getAuthors().stream()
                .map(author -> author.getId())
                .collect(Collectors.toSet());
        mockBookDto.setAuthorIds(authorIds);
    }

    @Test
    void testCreateNewBook_WhenValidBook_ThenCreateNewBook() {
//        assign
        when(authorRepository.findAllById(mockBookDto.getAuthorIds())).thenReturn(List.of(mockAuthor));
        when(bookRepository.save(any(Book.class))).thenReturn(mockBook);

//        act
        BookDto bookDto = bookService.createNewBook(mockBookDto);

//        assert
        assertThat(bookDto.getId()).isEqualTo(mockBookDto.getId());
        assertThat(bookDto.getIsbn()).isEqualTo(mockBookDto.getIsbn());
        assertThat(bookDto.getPrice()).isEqualTo(mockBookDto.getPrice());
        assertThat(bookDto.getAuthorIds()).isEqualTo(mockBookDto.getAuthorIds());
        assertThat(bookDto.getTitle()).isEqualTo(mockBookDto.getTitle());
        verify(authorRepository, times(1)).findAllById(mockBookDto.getAuthorIds());
        verify(bookRepository, times(1)).save(any(Book.class));
    }

    @Test
    void testCreateNewBook_WhenAuthorNotFound_ThenThrowException() {
//        assign
        when(authorRepository.findAllById(mockBookDto.getAuthorIds())).thenReturn(List.of());

//        act and assert
        assertThatThrownBy(() -> bookService.createNewBook(mockBookDto))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("some authors not found");
        verify(authorRepository, times(1)).findAllById(mockBookDto.getAuthorIds());
    }

    @Test
    void testUpdateBookById_WhenBookExists_ThenUpdateBook() {
//        assign
        mockBookDto.setTitle("Atomic Habits");
        when(bookRepository.findById(anyLong())).thenReturn(Optional.of(mockBook));
        when(authorRepository.findAllById(mockBookDto.getAuthorIds())).thenReturn(new ArrayList<>(List.of(mockAuthor)));
        when(bookRepository.save(any(Book.class))).thenReturn(mockBook);

//        act
        BookDto bookDto = bookService.updateBookById(mockBookDto, mockBookDto.getId());

//        assert
        assertThat(bookDto.getTitle()).isEqualTo(mockBookDto.getTitle());
        verify(bookRepository, times(1)).findById(anyLong());
        verify(authorRepository, times(1)).findAllById(mockBookDto.getAuthorIds());

    }

    @Test
    void testUpdateBookById_WhenBookDoesNotExists_ThenThrowException() {
//        assign
        when(bookRepository.findById(anyLong())).thenReturn(Optional.empty());

//        act and assert
        assertThatThrownBy(() -> bookService.updateBookById(mockBookDto, mockBookDto.getId()))
                .isInstanceOf(ResourceNotFoundException.class)
                        .hasMessage("book with id " + mockBookDto.getId() + " does not found");
        verify(bookRepository, times(1)).findById(anyLong());

    }

    @Test
    void testUpdateBookById_WhenAuthorIdsAreInvalid_ThenThrowException() {
//        assign
        when(authorRepository.findAllById(mockBookDto.getAuthorIds())).thenReturn(List.of());
        when(bookRepository.findById(anyLong())).thenReturn(Optional.of(mockBook));

//        act and assert
        assertThatThrownBy(() -> bookService.updateBookById(mockBookDto, mockBookDto.getId()))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Some author IDs are invalid");
        verify(bookRepository, times(1)).findById(anyLong());

    }

    @Test
    void testGetBookById_WhenBookExistById_ReturnBook() {
//        assign
        when(bookRepository.findById(mockBookDto.getId())).thenReturn(Optional.of(mockBook));

//        act
        BookDto bookDto = bookService.getBookById(mockBookDto.getId());

//        assert
        assertThat(bookDto).isNotNull();
        assertThat(bookDto.getId()).isEqualTo(mockBookDto.getId());
        verify(bookRepository, times(1)).findById(mockBookDto.getId());
    }

    @Test
    void testGetBookById_whenBookByIdDoesNotExists_ThenThrowException() {
//        assign
        when(bookRepository.findById(mockBookDto.getId())).thenReturn(Optional.empty());

//        act and act
        assertThatThrownBy(() -> bookService.getBookById(mockBookDto.getId()))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("book with id " + mockBookDto.getId() + " does not exists");
        verify(bookRepository, times(1)).findById(mockBookDto.getId());
    }

    @Test
    void testGetAllBooks_WhenBooksExits_ThenReturnListOfBooks() {
//       assign
        when(bookRepository.findAllWithAuthors()).thenReturn(List.of(mockBook));

//       act
        List<BookDto> bookDtos = bookService.getAllBooks();

//        assert
        assertThat(bookDtos).isNotNull();
        assertThat(bookDtos).isNotEmpty();
        verify(bookRepository, times(1)).findAllWithAuthors();
    }

    @Test
    void testGetAllBooks_WhenBooksDoesNotExists_ThenReturnEmptyBooksList() {
//        assign
        when(bookRepository.findAllWithAuthors()).thenReturn(List.of());

//        act
        List<BookDto> bookDtos = bookService.getAllBooks();

//        assert
        assertThat(bookDtos).isEmpty();
        verify(bookRepository, times(1)).findAllWithAuthors();
    }

    @Test
    void testGetBookByTitle_WhenBookExistByTitle_thenReturnBook() {
//        assign
        when(bookRepository.findByTitle(anyString())).thenReturn(Optional.of(mockBook));

//        act
        BookDto bookDto = bookService.getBookByTitle(mockBookDto.getTitle());

//        assert
        assertThat(bookDto).isNotNull();
        verify(bookRepository, times(1)).findByTitle(mockBookDto.getTitle());
    }

    @Test
    void testGetBookByTitle_WhenBookDoesNotExists_ThenThrowException() {
        //        assign
        when(bookRepository.findByTitle(anyString())).thenReturn(Optional.empty());

//        act and assert
        assertThatThrownBy(() -> bookService.getBookByTitle(mockBookDto.getTitle()))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("book with title " + mockBookDto.getTitle() + " not found");
        verify(bookRepository, times(1)).findByTitle(mockBookDto.getTitle());
    }

    @Test
    void testGetBookByAuthor_WhenBookExistsByAuthor_ThenReturnBooksList() {
//        assign
        when(authorRepository.findById(mockAuthorDto.getId())).thenReturn(Optional.of(mockAuthor));
        mockAuthor.getBooks().add(mockBook);

//        act
        List<BookDto> bookDtos = bookService.getBooksByAuthor(mockAuthorDto.getId());

//        assert
        assertThat(bookDtos).isNotEmpty();
        assertThat(mockAuthorDto.getId()).isIn(bookDtos.getFirst().getAuthorIds());
        verify(authorRepository, times(1)).findById(mockAuthorDto.getId());
    }

    @Test
    void testGetBooksByAuthor_WhenBooksDoesNotExistWithAuthor_ThenReturnEmptyBooksList() {
//        assign
        when(authorRepository.findById(mockAuthorDto.getId())).thenReturn(Optional.of(mockAuthor));

//        act
        List<BookDto> bookDtos = bookService.getBooksByAuthor(mockAuthorDto.getId());

//        assert
        assertThat(bookDtos).isEmpty();
        verify(authorRepository, times(1)).findById(mockAuthorDto.getId());
    }

    @Test
    void testGetBookByAuthor_WhenAuthorDoesNotExist_ThenThrowException() {
//        assign
        when(authorRepository.findById(mockAuthorDto.getId())).thenReturn(Optional.empty());

//        act
        assertThatThrownBy(() -> bookService.getBooksByAuthor(mockAuthorDto.getId()))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("author with id " + mockAuthor.getId() + " does not exists");
        verify(authorRepository, times(1)).findById(mockAuthorDto.getId());
    }

    @Test
    void testFindBooksPublishedAfterSpecificDate_WhenValidBooksExists_ThenReturnBooksList() {
//        assign
        when(bookRepository.findByPublishedDateAfter(mockBookDto.getPublishedDate())).thenReturn(List.of(mockBook));

//        act
        List<BookDto> bookDtos = bookService.findBooksPublishedAfterSpecificDate(mockBookDto.getPublishedDate());

//        assert
        assertThat(bookDtos).isNotEmpty();
        verify(bookRepository, times(1)).findByPublishedDateAfter(mockBookDto.getPublishedDate());
    }

    @Test
    void testFindBooksPublishedAfterSpecificDate_WhenNoValidBooksExists_ThenReturnBooksList() {
//        assign
        when(bookRepository.findByPublishedDateAfter(mockBookDto.getPublishedDate())).thenReturn(List.of());

//        act and assert
        assertThatThrownBy(() -> bookService.findBooksPublishedAfterSpecificDate(mockBookDto.getPublishedDate()))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("books after published date " + mockBookDto.getPublishedDate() + " not found");

        verify(bookRepository, times(1)).findByPublishedDateAfter(mockBookDto.getPublishedDate());
    }
}
