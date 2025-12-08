package com.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

@ExtendWith(MockitoExtension.class)
public class LionTest {

    @Mock
    Feline feline;

    @Test
    void getKittensShouldReturnOneWhenCalledTest() throws Exception {
        // Соблюдаем паттерн автотестирования ААА (я его называю триплЭй)
        // Average - Подготовили данные
        Lion lion = new Lion("Самец", feline);

        // Act - действие
        Mockito.when(feline.getKittens()).thenReturn(1);

        // Assert - подтверждаем/утверждаем что фактич. рез-т равен ожид. рез-ту
        Assertions.assertEquals(1, lion.getKittens());
    }

    @Test
    void getFoodShouldReturnPredatorFoodListWhenCalledTest() throws Exception {
        // Average
        Lion lion = new Lion("Самец", feline);

        // Act
        Mockito.when(feline.getFood("Хищник")).thenReturn(List.of("Животные", "Птицы", "Рыба"));

        // Assert
        Assertions.assertEquals(List.of("Животные", "Птицы", "Рыба"), lion.getFood());
    }

    @Test
    void constructorShouldThrowExceptionWhenSexIsInvalidTest() {
        // Average
        String invalidSex = "КотоПёс";

        // Act + Assert
        Assertions.assertThrows(Exception.class, () -> new Lion(invalidSex, feline));
    }
}
