package com.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

@ExtendWith(MockitoExtension.class)
    public class CatTest {

        @Mock
        Feline feline;

        @Test
        void getSoundReturnSoundTest() {
            // Average
            Cat cat = new Cat(feline);

            //Act + Assert
            Assertions.assertEquals("Мяу", cat.getSound());
        }

        @Test
        void getFoodReturnFoodTest() throws Exception{
            // Average
            Cat cat = new Cat(feline);

            // Act
            Mockito.when(feline.eatMeat()).thenReturn(List.of("Животные", "Птицы", "Рыба"));

            List<String> actual = cat.getFood();

            // Assertion
            Assertions.assertEquals(List.of("Животные", "Птицы", "Рыба"), actual);
            Mockito.verify(feline).eatMeat();
        }

    }
