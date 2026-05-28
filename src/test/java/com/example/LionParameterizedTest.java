package com.example;


import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)
public class LionParameterizedTest {

    private final String valueSex;
    private final boolean valueHasMane;

    public LionParameterizedTest(String valueSex, boolean valueHasMane){
        this.valueSex = valueSex;
        this.valueHasMane = valueHasMane;
    }

    @Parameterized.Parameters
    public static Object[][] setValuesLion() {
        return new Object[][]{
                {"Самец", true},
                {"Самка", false}
        };
    }

    @Test
    public void validConstructValues() throws Exception {
        Feline feline = new Feline();
        Lion lion = new Lion(valueSex, feline);
        boolean actualHasMane = lion.doesHaveMane();
        assertEquals("Етсть ли грива у льва? Определяется неверно",valueHasMane, actualHasMane);
    }
}
