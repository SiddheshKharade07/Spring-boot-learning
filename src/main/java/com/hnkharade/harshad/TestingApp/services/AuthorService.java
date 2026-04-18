package com.hnkharade.harshad.TestingApp.services;

import com.hnkharade.harshad.TestingApp.dto.AuthorDto;
import com.hnkharade.harshad.TestingApp.entities.Author;
import com.hnkharade.harshad.TestingApp.entities.Book;
import com.hnkharade.harshad.TestingApp.exceptions.ResourceNotFoundException;
import com.hnkharade.harshad.TestingApp.repositories.AuthorRepository;
import com.hnkharade.harshad.TestingApp.repositories.BookRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class AuthorService {

    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;
    private final ModelMapper modelMapper;

    public AuthorDto createNewAuthor(AuthorDto authorDto) {
        if(authorRepository.existsByEmail(authorDto.getEmail())) {
            throw new RuntimeException("Author with email " + authorDto.getEmail() + " already exists");
        }
        Author author = modelMapper.map(authorDto, Author.class);
        author = authorRepository.save(author);

        return modelMapper.map(author, AuthorDto.class);
    }

    public AuthorDto getAuthorById(Long id) {
        Author author = authorRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("author with id " + id + " not found"));
        return modelMapper.map(author, AuthorDto.class);
    }

    public Boolean deleteAuthorById(Long id) {
        Author author = authorRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("author with id " + id + " does not exists"));
        Set<Book> authorBooks = author.getBooks();

        if(authorBooks.size() > 0) {
            List<Long> bookIds = authorBooks.stream()
                    .map(book -> book.getId())
                    .collect(Collectors.toList());

            bookRepository.deleteAllById(bookIds);
        }
        authorRepository.delete(author);
        return true;
    }

    public AuthorDto getAuthorByName(String name) {
        Author author = authorRepository.findByName(name).orElseThrow(() -> new ResourceNotFoundException("author with name " + name + " not found"));
        return modelMapper.map(author, AuthorDto.class);
    }

    public List<AuthorDto> getAllAuthors() {
        List<Author> authors = authorRepository.findAll();
        List<AuthorDto> authorDtos = authors.stream()
                .map(author -> modelMapper.map(author, AuthorDto.class))
                .collect(Collectors.toList());

        return authorDtos;
    }

    public AuthorDto updateAuthorById(Long id, @Valid AuthorDto authorDto) {
        Author author = authorRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("author with id " + id + " does not exists"));
        author.setName(authorDto.getName());
        author.setEmail(authorDto.getEmail());
        authorRepository.save(author);

        return modelMapper.map(author, AuthorDto.class);
    }
}
