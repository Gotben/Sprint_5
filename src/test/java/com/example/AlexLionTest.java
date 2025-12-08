package com.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

@ExtendWith(MockitoExtension.class)
public class AlexLionTest {
    @Mock
    Feline feline;

    @Test
    void getFriendsShouldReturnListOfFriendsTest() throws Exception{
        // Average
        AlexLion alexLion = new AlexLion(feline);

        // Act
        List<String> friends = alexLion.getFriends();

        // Assert
        Assertions.assertEquals(List.of("Марти", "Глория", "Мелман"),friends);
    }

    @Test
    void getPlaceOfLivingShouldReturnZooTest() throws Exception {
        // Average
        AlexLion alexLion = new AlexLion(feline);

        // Act
        String place = alexLion.getPlaceOfLiving();

        // Assert
        Assertions.assertEquals("Нью-Йоркский зоопарк", place);
    }

    @Test
    void getKittensShouldReturnZeroTest() throws Exception{
        // Average
        AlexLion alexLion = new AlexLion(feline);

        // Act
        int kittens = alexLion.getKittens();

        // Assert
        Assertions.assertEquals(0, kittens);
    }

    @Test
    void doesHaveManeShouldReturnTrueForMaleLionTest() throws Exception {
        // Average
        AlexLion alexLion = new AlexLion(feline);

        // Act
        boolean hasMane = alexLion.doesHaveMane();

        // Assert
        Assertions.assertTrue(hasMane);
    }

    @Test
    void getFoodShouldReturnPredatorFoodListTest() throws Exception{
        // Average
        AlexLion alexLion = new AlexLion(feline);

        // Act
        Mockito.when(feline.getFood("Хищник")).thenReturn(List.of("Животные", "Птицы", "Рыба"));
        List<String> food = alexLion.getFood();

        // Assert
        Assertions.assertEquals(List.of("Животные", "Птицы", "Рыба"), food);
        Mockito.verify(feline).getFood("Хищник");
    }
}
