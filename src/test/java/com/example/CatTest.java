package com.example;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.List;

import static org.junit.Assert.assertEquals;

@RunWith(MockitoJUnitRunner.class)
public class CatTest {

    @Mock
    Feline feline;

    Cat cat;

    @Before
    public void setMockObject() {
        cat = new Cat(feline);
    }

    @Test
    public void getSoundReturnStringValue(){
        String expectedSound = "Мяу";
        String actualSound = cat.getSound();
        assertEquals("Кошка издает странный звук, кошка сломалась", expectedSound, actualSound);
    }

    @Test
    public void getFoodReturnListPredatorFood() throws Exception {
        List<String> expectedList = List.of("Животные", "Птицы", "Рыба");
        Mockito.when(feline.eatMeat()).thenReturn(expectedList);
        List<String> actualList = cat.getFood();
        assertEquals("Метод не смог вернуть список еды", expectedList, actualList);
    }
}
