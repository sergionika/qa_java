package com.example;

import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertEquals;

public class FelineTest {
    private final Feline feline = new Feline();

    @Test
    public void eatMeatReturnPredatorFood() throws Exception {
        List<String> expectedFood = List.of("Животные", "Птицы", "Рыба");
        List<String> actualFood = feline.eatMeat();
        assertEquals("Список не соответсвует либо отсутсвует", expectedFood, actualFood);
    }

    @Test
    public void getFamilyReturnFelineFamily(){
        String family = feline.getFamily();
        assertEquals("Наименование вида животнога не соответсвует","Кошачьи", family);
    }

    @Test
    public void getKittensReturnValueKittens(){
        int actualFood = feline.getKittens();
        assertEquals("Метод вернул другую сумму котиков",1, actualFood);
    }
}
