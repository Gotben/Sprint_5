package com.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class ParameterizedTests {

    @Mock
    Feline feline;

    // Параметризованный тест для Lion.doesHaveMane()
    @ParameterizedTest
    @CsvSource({
            "Самец, true",
            "Самка, false"
    })
    void doesHaveManeShouldReturnSexAndManeTest(String sex, boolean expected) throws Exception {
        // Average
        Lion lion = new Lion(sex, feline);

        // Act
        boolean actual = lion.doesHaveMane();

        // Assert
        Assertions.assertEquals(expected, actual);
    }

    // Параметризованный тест для Feline.getKittens(int)
    @ParameterizedTest
    @CsvSource({
            "1, 1",
            "2, 2",
            "0, 0"
    })
    void getKittensReturnNumberOfKittensTest(int kittens, int expected) {
        // Average
        Feline feline = new Feline();

        // Act + Assert
        Assertions.assertEquals(expected, feline.getKittens(kittens));
    }
}

