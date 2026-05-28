package com.example;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)
public class FelineParameterizedTest {
    private final Feline feline = new Feline();
    private final int kittens;

    public FelineParameterizedTest(int kittens) {
        this.kittens = kittens;
    }

    @Parameterized.Parameters
    public static Object[][] setCountKittens() {
        return new Object[][]{
                {0},
                {1},
                {2}
        };
    }

    @Test
    public void getKittensReturnCountKittens(){
        int actualKittens = feline.getKittens(kittens);
        assertEquals("Количество котиков не соответсвует заявленному количеству", kittens, actualKittens);
    }
}
