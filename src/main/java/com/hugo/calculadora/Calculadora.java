package com.hugo.calculadora;

public class Calculadora {

    public double sumar(double a, double b) {
        return a + b;
    }

    public double restar(double a, double b) {
        return a - b;
    }

    public double multiplicar(double a, double b) {
        return a * b;
    }

    public double dividir(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("No se puede dividir entre cero");
        }
        return a / b;
    }

    public double raizCuadrada(double a) {
        if (a < 0) {
            throw new ArithmeticException("No existe la raiz cuadrada de un numero negativo");
        }
        if (a == 0) {
            return 0;
        }
        double x = a >= 1 ? a : 1;
        for (int i = 0; i < 100; i++) {
            double siguiente = dividir(sumar(x, dividir(a, x)), 2);
            double diferencia = restar(siguiente, x);
            if (diferencia < 0) {
                diferencia = restar(0, diferencia);
            }
            if (diferencia < 0.000000001) {
                return siguiente;
            }
            x = siguiente;
        }
        return x;
    }
}