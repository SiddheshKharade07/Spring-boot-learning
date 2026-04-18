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
import java.util.HashSet;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;


@Import(TestContainerConfiguration.class)
@ExtendWith(MockitoExtension.class)
public class AuthorServiceTest {

    @Mock
    private AuthorRepository authorRepository;

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private AuthorService authorService;

    @Spy
    private ModelMapper modelMapper;

    private Author mockAuthor;
    private AuthorDto mockAuthorDto;

    private Book mockBook;
    private BookDto mockBookDto;

    @BeforeEach
    void setup() {
        mockAuthor = Author.builder()
                .id(1L)
                .name("J. K. Rowling")
                .email("jkrowls@example.com")
                .books(new HashSet<>())
                .build();

        mockAuthorDto = AuthorDto.builder()
                .id(1L)
                .name("J. K. Rowling")
                .email("jkrowls@example.com")
                .build();

        mockBook = Book.builder()
                .id(1L)
                .title("Harry Potter")
                .price(500.0)
                .isbn(123456789L)
                .authors(new HashSet<>())
                .publishedDate(LocalDate.of(2020, 9, 2))
                .build();

        mockBookDto = BookDto.builder()
                .id(1L)
                .title("Harry Potter")
                .price(500.0)
                .isbn(123456789L)
                .authorIds(new HashSet<>())
                .publishedDate(LocalDate.of(2020, 9, 2))
                .build();
    }

    @Test
    void testCreateNewAuthor_WhenValidAuthor_ThenCreateAuthor() {
//        assign
        when(authorRepository.existsByEmail(anyString())).thenReturn(false);
        when(authorRepository.save(any(Author.class))).thenReturn(mockAuthor);

//        act
        AuthorDto authorDto = authorService.createNewAuthor(mockAuthorDto);

//        assert
        assertThat(authorDto.getEmail()).isEqualTo(mockAuthor.getEmail());
        assertThat(authorDto.getName()).isEqualTo(mockAuthor.getName());
    }

    @Test
    void testCreateNewAuthor_WhenAuthorIsNotValid_ThenThrowException() {
//        assign
        when(authorRepository.existsByEmail(anyString())).thenReturn(true);

//        act and assert
        assertThatThrownBy(() -> authorService.createNewAuthor(mockAuthorDto))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Author with email " + mockAuthor.getEmail() + " already exists");
    }

    @Test
    void testGetAuthorById_WhenAuthorIsPresent_ThenReturnAuthor() {
//        assign
        when(authorRepository.findById(mockAuthorDto.getId())).thenReturn(Optional.of(mockAuthor));

//        act
        AuthorDto authorDto = authorService.getAuthorById(mockAuthorDto.getId());

//        assert
        assertThat(authorDto).isNotNull();
        assertThat(authorDto.getId()).isEqualTo(mockAuthor.getId());
        assertThat(authorDto.getName()).isEqualTo(mockAuthor.getName());
        assertThat(authorDto.getEmail()).isEqualTo(mockAuthor.getEmail());
    }

    @Test
    void testGetAuthorById_WhenAuthorIsNotPresent_ThenThrowException() {
//        assign
        when(authorRepository.findById(mockAuthorDto.getId())).thenReturn(Optional.empty());

//        act and assert
        assertThatThrownBy(() -> authorService.getAuthorById(mockAuthorDto.getId()))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("author with id " + mockAuthor.getId() + " not found");
    }

    @Test
    void testGetAuthorByName_WhenAuthorIsPresent_ThenReturnAuthor() {
//        assign
        when(authorRepository.findByName(mockAuthorDto.getName())).thenReturn(Optional.of(mockAuthor));

//        act
        AuthorDto authorDto = authorService.getAuthorByName(mockAuthorDto.getName());

//        assert
        assertThat(authorDto).isNotNull();
        assertThat(authorDto.getId()).isEqualTo(mockAuthor.getId());
        assertThat(authorDto.getName()).isEqualTo(mockAuthor.getName());
        assertThat(authorDto.getEmail()).isEqualTo(mockAuthor.getEmail());
    }

    @Test
    void testGetAuthorByName_WhenAuthorIsNotPresent_ThenThrowException() {
//        assign
        when(authorRepository.findByName(mockAuthorDto.getName())).thenReturn(Optional.empty());

//        act and assert
        assertThatThrownBy(() -> authorService.getAuthorByName(mockAuthorDto.getName()))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("author with name " + mockAuthor.getName() + " not found");
    }

    @Test
    void testGetAllAuthors_WhenAuthorsExists_ThenReturnAuthorsList() {
//        assign
        when(authorRepository.findAll()).thenReturn(List.of(mockAuthor));

//        act
        List<AuthorDto> authorDtos = authorService.getAllAuthors();

//        assert
        assertThat(authorDtos).isNotEmpty();
    }

    @Test
    void testGetAllAuthors_WhenAuthorsDoesNotExists_ThenReturnEmptyAuthorsList() {
//        assign
        when(authorRepository.findAll()).thenReturn(List.of());

//        act
        List<AuthorDto> authorDtos = authorService.getAllAuthors();

//        assert
        assertThat(authorDtos).isEmpty();
    }

    @Test
    void testUpdateAuthorById_WhenAuthorExists_ThenUpdateAuthor() {
//        assign
        when(authorRepository.findById(mockAuthor.getId())).thenReturn(Optional.of(mockAuthor));
        mockAuthor.setName("james clear");
        when(authorRepository.save(mockAuthor)).thenReturn(mockAuthor);

//        act
        AuthorDto authorDto = authorService.updateAuthorById(mockAuthorDto.getId(), mockAuthorDto);

//        act
        assertThat(authorDto.getId()).isEqualTo(mockAuthor.getId());
        assertThat(authorDto.getName()).isEqualTo(mockAuthor.getName());
        assertThat(authorDto.getEmail()).isEqualTo(mockAuthor.getEmail());
        verify(authorRepository, times(1)).save(mockAuthor);
        verify(authorRepository, times(1)).findById(mockAuthorDto.getId());
    }

    @Test
    void testUpdateAuthorById_WhenAuthorDoesNotExists_ThenThrowException() {
//        assign
        when(authorRepository.findById(mockAuthor.getId())).thenReturn(Optional.empty());

//        act and assert
        assertThatThrownBy(() -> authorService.updateAuthorById(mockAuthorDto.getId(), mockAuthorDto))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("author with id " + mockAuthorDto.getId() + " does not exists");
        verify(authorRepository, times(1)).findById(mockAuthorDto.getId());
    }

    @Test
    void testDeleteAuthorById_WhenAuthorExistsWithBook_ThenDeleteBooksWithAuthor() {
//        assign
        mockBookDto.getAuthorIds().add(mockAuthor.getId());
        mockBook.getAuthors().add(mockAuthor);
        mockAuthor.getBooks().add(mockBook);
        when(authorRepository.findById(mockAuthorDto.getId())).thenReturn(Optional.of(mockAuthor));
        doNothing().when(bookRepository).deleteAllById(anyList());
        doNothing().when(authorRepository).delete(mockAuthor);

//        act and assert
        assertThatCode(() -> authorService.deleteAuthorById(mockAuthorDto.getId()))
                .doesNotThrowAnyException();

        verify(authorRepository, times(1)).findById(mockAuthorDto.getId());
        verify(authorRepository, times(1)).delete(mockAuthor);
        verify(bookRepository, times(1)).deleteAllById(anyList());
    }

    @Test
    void testDeleteAuthorById_WhenAuthorExistsWithoutBooks_ThenDeleteAuthor() {
        when(authorRepository.findById(mockAuthorDto.getId())).thenReturn(Optional.of(mockAuthor));
        doNothing().when(authorRepository).delete(mockAuthor);

//        act and assert
        assertThatCode(() -> authorService.deleteAuthorById(mockAuthorDto.getId()))
                .doesNotThrowAnyException();

        verify(authorRepository, times(1)).findById(mockAuthorDto.getId());
        verify(authorRepository, times(1)).delete(mockAuthor);
        verify(bookRepository, never()).deleteAllById(anyList());
    }

    @Test
    void testDeleteAuthorById_WhenAuthorDoesNotExists_ThenThrowException() {
//        assign
        when(authorRepository.findById(mockAuthorDto.getId())).thenReturn(Optional.empty());

//        act and assert
        assertThatThrownBy(() -> authorService.deleteAuthorById(mockAuthorDto.getId()))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("author with id " + mockAuthorDto.getId() + " does not exists");
        verify(authorRepository, times(1)).findById(mockAuthorDto.getId());
    }
}