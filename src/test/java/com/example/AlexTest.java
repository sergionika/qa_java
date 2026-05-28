package com.example;

import org.junit.Before;
import org.junit.Test;
import java.util.List;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class AlexTest {

    Alex alex;

    @Before
    public void setAlexObject() throws Exception {
        Feline feline = new Feline();
        alex = new Alex(feline);
    }

    @Test
    public void validConstructForAlex() {
        boolean actualHasMane = alex.doesHaveMane();
        assertTrue("Кажется Алекс стал лысым львом", actualHasMane);
    }

    @Test
    public void getKittensReturnZero() {
        int expectedNumber = 0;
        int actualNumber = alex.getKittens();
        assertEquals("У Алекса появились потомство? Тут точно какая-то ошибка", expectedNumber, actualNumber);
    }

    @Test
    public void getFriends(){
        List<String> expectedList = List.of("Марти", "Глория", "Мелман");
        List<String> actualList = alex.getFriends();
        assertEquals("Что-то случилось с друзьми Алекса", expectedList, actualList);
    }

    @Test
    public void getPlaceOfLiving(){
        String expectedPlace = "Нью-Йоркский зоопарк";
        String actualPlace = alex.getPlaceOfLiving();
        assertEquals("Кажется Алекс сбежал из зоопарка", expectedPlace, actualPlace);
    }
}
