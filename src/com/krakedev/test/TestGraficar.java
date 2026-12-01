
package com.krakedev.test;

import com.krakedev.figuras.Graficador;
import com.krakedev.figuras.Cuadrado;
import com.krakedev.figuras.Rectangulo;
import com.krakedev.figuras.Triangulo;

public class TestGraficar {

    public static void main(String[] args) {

        Graficador graficador = new Graficador();

        Cuadrado cuadrado = new Cuadrado(
                "Cuadrado", "Rojo", 5
        );

        Rectangulo rectangulo = new Rectangulo(
                "Rectangulo", "Azul", 4, 6
        );

        Triangulo triangulo = new Triangulo(
                "Triangulo", "Verde",
                6, 4, 5, 5, 6
        );

        graficador.graficar(cuadrado);
        graficador.graficar(rectangulo);
        graficador.graficar(triangulo);

    }

}
