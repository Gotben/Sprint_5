package com.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

@ExtendWith(MockitoExtension.class)
public class FelineTest {

    @Test
    void eatMeat_ReturnFood() throws Exception {
        // Average
        Feline feline = new Feline();

        // Act + Assert
        Assertions.assertEquals(List.of("Животные", "Птицы", "Рыба"), feline.eatMeat());
    }

    @Test
    void getFamily_ReturnFiline() {
        // Average
        Feline feline = new Feline();

        // Act + Assert
        Assertions.assertEquals("Кошачьи", feline.getFamily());
    }



    @Test
    void getKittens_ShouldReturnOne_WhenCalled() {
        Feline feline = new Feline();
        Assertions.assertEquals(1, feline.getKittens());
    }


}
