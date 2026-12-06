# Calculadora científica en Java

Calculadora científica desarrollada en Java con la técnica de **desarrollo dirigido por pruebas (TDD)**, como parte de la actividad de calidad de software.

## Operaciones

| Operación | Método |
|---|---|
| Suma | `sumar(a, b)` |
| Resta | `restar(a, b)` |
| Multiplicación | `multiplicar(a, b)` |
| División | `dividir(a, b)` (lanza `ArithmeticException` si `b` es 0) |
| Raíz cuadrada | `raizCuadrada(a)` (lanza `ArithmeticException` si `a` es negativo) |
| Exponencial con base e | `exponencial(x)` |

## Tecnologías

- Java 17
- Maven
- JUnit 5

## Cómo ejecutar las pruebas

Desde la carpeta del proyecto:

```
mvn test
```

## Proceso TDD

Cada operación se desarrolló con el ciclo:

1. **Rojo:** se escribe una prueba que falla.
2. **Verde:** se escribe el código mínimo para que la prueba pase.
3. **Refactorizar:** se mejora el código sin romper las pruebas.

## Autor

Hugo Guadarrama Díaz