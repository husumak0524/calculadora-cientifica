package com.hugo.calculadora;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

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

    @Test
    void dividirDosNumeros() {
        Calculadora calc = new Calculadora();
        assertEquals(2.5, calc.dividir(5.0, 2.0), 0.0001);
    }

    @Test
    void dividirEntreCeroLanzaExcepcion() {
        Calculadora calc = new Calculadora();
        assertThrows(ArithmeticException.class, () -> calc.dividir(5.0, 0.0));
    }

    @Test
    void raizCuadradaDeNumeroExacto() {
        Calculadora calc = new Calculadora();
        assertEquals(3.0, calc.raizCuadrada(9.0), 0.0001);
    }

    @Test
    void raizCuadradaDeNumeroNoExacto() {
        Calculadora calc = new Calculadora();
        assertEquals(1.41421356, calc.raizCuadrada(2.0), 0.0001);
    }

    @Test
    void raizCuadradaDeCeroEsCero() {
        Calculadora calc = new Calculadora();
        assertEquals(0.0, calc.raizCuadrada(0.0), 0.0001);
    }

    @Test
    void raizCuadradaDeNumeroNegativoLanzaExcepcion() {
        Calculadora calc = new Calculadora();
        assertThrows(ArithmeticException.class, () -> calc.raizCuadrada(-4.0));
    }

    @Test
    void exponencialDeCeroEsUno() {
        Calculadora calc = new Calculadora();
        assertEquals(1.0, calc.exponencial(0.0), 0.0001);
    }

    @Test
    void exponencialDeUnoEsE() {
        Calculadora calc = new Calculadora();
        assertEquals(2.718281828, calc.exponencial(1.0), 0.0001);
    }

    @Test
    void exponencialDeDos() {
        Calculadora calc = new Calculadora();
        assertEquals(7.389056099, calc.exponencial(2.0), 0.0001);
    }

    @Test
    void exponencialDeNumeroNegativo() {
        Calculadora calc = new Calculadora();
        assertEquals(0.367879441, calc.exponencial(-1.0), 0.0001);
    }
}