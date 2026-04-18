package com.hnkharade.harshad.TestingApp.repositories;

import com.hnkharade.harshad.TestingApp.TestContainerConfiguration;
import com.hnkharade.harshad.TestingApp.entities.Author;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@Import(TestContainerConfiguration.class)
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class AuthorRepositoryTest {

    @Autowired
    private AuthorRepository authorRepository;

    private Author testAuthor;

    @BeforeEach
    void setup() {
        testAuthor = Author.builder()
                .name("J. K. Rowling")
                .email("jkrowls@example.com")
                .build();
    }

    @Test
    void testFindByName_WhenAuthorExists_ThenReturnAuthor() {
//        arrange
        authorRepository.save(testAuthor);

//        act
        Optional<Author> author = authorRepository.findByName(testAuthor.getName());

//        assert
        assertThat(author).isNotNull();
        assertThat(author.get().getName()).isEqualTo(testAuthor.getName());
        assertThat(author.get().getEmail()).isEqualTo(testAuthor.getEmail());
    }

    @Test
    void testFindByName_WhenAuthorDoesNotExist_ReturnNull() {
//        Given
        String name = "J. K. Rowling";

//        act
        Optional<Author> author = authorRepository.findByName(name);

//        assert
        assertThat(author).isEmpty();
    }

    @Test
    void testExistsByEmail_whenAuthorExists_thenReturnTrue() {
//        arrange
        authorRepository.save(testAuthor);

//        act
        Boolean isExist = authorRepository.existsByEmail(testAuthor.getEmail());

//        assert
        assertThat(isExist).isEqualTo(true);
        assertThat(isExist).isTrue();
    }

    @Test
    void testExistsByEmail_whenAuthorDoesNotExists_thenReturnFalse() {
//        Given
        String email = "jkrowls@example.com";

//        act
        Boolean isExist = authorRepository.existsByEmail(email);

//        assert
        assertThat(isExist).isEqualTo(false);
        assertThat(isExist).isFalse();
    }

}
