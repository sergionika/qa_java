package com.example;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.List;

import static org.junit.Assert.assertEquals;

@RunWith(MockitoJUnitRunner.class)
public class LionTest {

    @Mock
    Feline feline;

    @Test
    public void constructLionReturnException() throws Exception {
        String expectedMessage = "Используйте допустимые значения пола животного - самей или самка";
        try {
            new Lion("Львёнок", feline);
        } catch (Exception exception) {
            assertEquals("Текст ошибки несоответсвует ожидаемому", expectedMessage, exception.getMessage());
        }
    }

    @Test
    public void getKittensReturnValue() throws Exception {
        int expectedKittens = 1;
        Mockito.when(feline.getKittens()).thenReturn(expectedKittens);
        Lion lion = new Lion("Самка", feline);
        int actualKittens = lion.getKittens();
        assertEquals("Неверное количество котиков", expectedKittens, actualKittens);
    }

    @Test
    public void getFoodReturnPredatorList() throws Exception {
        List<String> expectedList = List.of("Животные", "Птицы", "Рыба");
        Mockito.when(feline.getFood("Хищник")).thenReturn(expectedList);
        Lion lion = new Lion("Самец", feline);
        List<String> actualList = lion.getFood();
        assertEquals(expectedList, actualList);
    }
}
