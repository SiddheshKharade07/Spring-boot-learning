package com.hnkharade.harshad.TestingApp;

import jakarta.persistence.EntityManagerFactory;
import lombok.extern.slf4j.Slf4j;
import org.assertj.core.api.Assertions;
import org.assertj.core.data.Offset;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

@SpringBootTest
@Slf4j
class TestingAppApplicationTests {

    @BeforeAll
    @DisplayName("before all method test")
    static void setupOnce() {
        log.info("Setting config before each method");
    }

    @AfterEach
    void tearDownOnce() {
        log.info("releasing resources");
    }

    @BeforeEach
    @DisplayName("before each method test")
    void setupEach() {
        log.info("Setting up config before all methods");
    }

	@Test
    @DisplayName("test one")
	void testOne() {
        log.info("This is the first test case");
        int a = 5;
        int b = 5;

        int result = addTwoNumbers(a, b);
//        Assertions.assertEquals(a+b, result);

        assertThat(result).isEqualTo(a+b).isCloseTo(8, Offset.offset(2));
        assertThat("Ball").isGreaterThan("Apple");
        assertThat("Apple").startsWith("App").endsWith("le").hasSize(5);
	}



    @Test
    @DisplayName("test two")
    void testDivideTwoNumbers_WhenDenominatorIsZero_ThenArithmeticException() {
        log.info("This is the second test case");
        int a = 5;
        int b = 0;

        assertThatThrownBy(() -> divideTwoNumbers(a, b))
                .isInstanceOf(ArithmeticException.class )
                .hasMessage("Tried to divide by zero");
    }

    int addTwoNumbers(int a, int b) {
        return a+b;
    }

    double divideTwoNumbers(int a, int b) {
        try {
            return a/b;
        } catch (ArithmeticException exception) {
            log.error("exception occurred: " + exception.getLocalizedMessage());
            throw new ArithmeticException("Tried to divide by zero");
        }
    }

}
