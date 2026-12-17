package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CalculatorTest {

    @Test
    void addition_de_deux_entiers() {
        assertEquals(5, new Calculator().add(2, 3));
    }
}
