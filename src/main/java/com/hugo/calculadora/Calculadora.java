package com.hugo.calculadora;

public class Calculadora {

    private static final double PRECISION = 1e-9;
    private static final int MAX_ITERACIONES = 100;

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

    /**
     * Raiz cuadrada por el metodo de Newton:
     * x(n+1) = (x(n) + a / x(n)) / 2
     */
    public double raizCuadrada(double a) {
        if (a < 0) {
            throw new ArithmeticException("No existe la raiz cuadrada de un numero negativo");
        }
        if (a == 0) {
            return 0;
        }
        double x = a >= 1 ? a : 1;
        for (int i = 0; i < MAX_ITERACIONES; i++) {
            double siguiente = dividir(sumar(x, dividir(a, x)), 2);
            if (valorAbsoluto(restar(siguiente, x)) < PRECISION) {
                return siguiente;
            }
            x = siguiente;
        }
        return x;
    }

    /**
     * Exponencial con base e.
     * Para x negativo se usa e^(-x) = 1 / e^x.
     * Para x mayor que 1 se usa e^x = (e^(x/2))^2, para que la serie converja rapido.
     */
    public double exponencial(double x) {
        if (x < 0) {
            return dividir(1, exponencial(restar(0, x)));
        }
        if (x > 1) {
            double mitad = exponencial(dividir(x, 2));
            return multiplicar(mitad, mitad);
        }
        return serieDeTaylor(x);
    }

    /**
     * Serie de Taylor para x entre 0 y 1:
     * e^x = 1 + x + x^2/2! + x^3/3! + ...
     * Cada termino se obtiene del anterior: termino(n) = termino(n-1) * x / n
     */
    private double serieDeTaylor(double x) {
        double termino = 1;
        double suma = 1;
        for (int n = 1; n <= MAX_ITERACIONES; n++) {
            termino = dividir(multiplicar(termino, x), n);
            suma = sumar(suma, termino);
            if (valorAbsoluto(termino) < PRECISION) {
                break;
            }
        }
        return suma;
    }

    private double valorAbsoluto(double x) {
        return x < 0 ? restar(0, x) : x;
    }
}