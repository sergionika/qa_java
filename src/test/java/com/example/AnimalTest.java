package com.example;

import org.junit.Test;
import java.util.List;
import static org.junit.Assert.assertEquals;

public class AnimalTest {
    private final Animal animal = new Animal();

    @Test
    public void getFoodReturnHerbivoreFood() throws Exception {
        List<String> expectedFood = List.of("Трава", "Различные растения");
        List<String> herbivoreFoods = animal.getFood("Травоядное");
        assertEquals("Список еды для травоядных животных не соответсвует", expectedFood, herbivoreFoods);
    }

    @Test
    public void getFoodReturnPredatorFood() throws Exception{
        List<String> expectedFood = List.of("Животные", "Птицы", "Рыба");
        List<String> predatorFoods = animal.getFood("Хищник");
        assertEquals("Список еды для хищных животных не соответсвует", expectedFood, predatorFoods);
    }

    @Test
    public void getFoodReturnException() throws Exception{
        String expectedMessage = "Неизвестный вид животного, используйте значение Травоядное или Хищник";
        try {
            List<String> actualMessage = animal.getFood("Падальщик");
        } catch (Exception exception) {
            assertEquals("Текст ошибки несоответсвует ожидаемому", expectedMessage, exception.getMessage());
        }
    }

    @Test
    public void getFamily(){
        String expectedMessage = "Существует несколько семейств: заячьи, беличьи, мышиные, кошачьи, псовые, медвежьи, куньи";
        String actualMessage = animal.getFamily();
        assertEquals("Текст сообщения не соответсвует ожидаемому", expectedMessage, actualMessage);
    }
}
