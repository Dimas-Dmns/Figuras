
package com.krakedev.test;

import com.krakedev.figuras.Figura;
import com.krakedev.figuras.Cuadrado;
import com.krakedev.figuras.Triangulo;

public class TestFiguras {

    public static void main(String[] args) {

        Figura figura = new Cuadrado(
                "Cuadrado", "Rojo", 5
        );

        Figura triangulo = new Triangulo(
                "Triangulo", "Azul",
                6, 4, 5, 5, 6
        );

        System.out.println(figura);
        System.out.println(triangulo);

        System.out.println("Perimetro figura: "
                + figura.calcularPerimetro());

        System.out.println("Area figura: "
                + figura.calcularArea());

    }

}
