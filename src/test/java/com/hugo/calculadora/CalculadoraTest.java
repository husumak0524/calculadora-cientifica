package com.hugo.calculadora;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class CalculadoraTest {

    @Test
    void sumarDosNumerosPositivos() {
        Calculadora calc = new Calculadora();
        assertEquals(5.0, calc.sumar(2.0, 3.0), 0.0001);
    }

    @Test
    void restarDosNumeros() {
        Calculadora calc = new Calculadora();
        assertEquals(2.0, calc.restar(5.0, 3.0), 0.0001);
    }

    @Test
    void multiplicarDosNumeros() {
        Calculadora calc = new Calculadora();
        assertEquals(12.0, calc.multiplicar(4.0, 3.0), 0.0001);
    }
}