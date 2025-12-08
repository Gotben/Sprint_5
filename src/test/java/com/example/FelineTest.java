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
    void eatMeatReturnFoodTest() throws Exception {
        // Average
        Feline feline = new Feline();

        // Act + Assert
        Assertions.assertEquals(List.of("Животные", "Птицы", "Рыба"), feline.eatMeat());
    }

    @Test
    void getFamilyReturnFilineTest() {
        // Average
        Feline feline = new Feline();

        // Act + Assert
        Assertions.assertEquals("Кошачьи", feline.getFamily());
    }



    @Test
    void getKittensShouldReturnOneWhenCalledTest() {
        Feline feline = new Feline();
        Assertions.assertEquals(1, feline.getKittens());
    }


}
