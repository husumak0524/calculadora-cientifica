package com.hugo.calculadora;

/**
 * Calculadora cientifica desarrollada con TDD.
 *
 * Ofrece las cuatro operaciones basicas, la raiz cuadrada y la exponencial
 * con base e. La raiz y la exponencial no usan la libreria matematica: se
 * calculan con metodos aproximados que solo emplean las operaciones basicas
 * de esta misma clase.
 */
public class Calculadora {

    /** Diferencia minima entre dos aproximaciones para dar el calculo por terminado (10^-9). */
    private static final double PRECISION = 1e-9;

    /** Limite de iteraciones, para que ningun calculo quede en un ciclo infinito. */
    private static final int MAX_ITERACIONES = 100;

    /**
     * Suma dos numeros reales.
     *
     * @param a primer sumando
     * @param b segundo sumando
     * @return a + b
     */
    public double sumar(double a, double b) {
        return a + b;
    }

    /**
     * Resta dos numeros reales.
     *
     * @param a minuendo
     * @param b sustraendo
     * @return a - b
     */
    public double restar(double a, double b) {
        return a - b;
    }

    /**
     * Multiplica dos numeros reales.
     *
     * @param a primer factor
     * @param b segundo factor
     * @return a * b
     */
    public double multiplicar(double a, double b) {
        return a * b;
    }

    /**
     * Divide dos numeros reales.
     *
     * @param a dividendo
     * @param b divisor
     * @return a / b
     * @throws ArithmeticException si el divisor es cero
     */
    public double dividir(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("No se puede dividir entre cero");
        }
        return a / b;
    }

    /**
     * Calcula la raiz cuadrada por el metodo de Newton:
     * x(n+1) = (x(n) + a / x(n)) / 2
     * Se repite hasta que dos aproximaciones consecutivas difieren menos
     * que PRECISION.
     *
     * @param a numero del que se calcula la raiz
     * @return la raiz cuadrada de a
     * @throws ArithmeticException si a es negativo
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
     * Calcula e elevado a x.
     * Para x negativo se usa e^(-x) = 1 / e^x.
     * Para x mayor que 1 se usa e^x = (e^(x/2))^2, para que la serie converja rapido.
     * En los demas casos se aplica la serie de Taylor.
     *
     * @param x exponente
     * @return e elevado a x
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
     * Serie de Taylor de la exponencial para x entre 0 y 1:
     * e^x = 1 + x + x^2/2! + x^3/3! + ...
     * Cada termino se obtiene del anterior: termino(n) = termino(n-1) * x / n
     *
     * @param x exponente, entre 0 y 1
     * @return aproximacion de e elevado a x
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

    /**
     * Devuelve el valor absoluto sin usar la libreria matematica.
     *
     * @param x numero real
     * @return x sin signo
     */
    private double valorAbsoluto(double x) {
        return x < 0 ? restar(0, x) : x;
    }
}