
package com.krakedev.figuras;

public class Triangulo extends Figura {

    private int base;
    private int altura;
    private int ladoA;
    private int ladoB;
    private int ladoC;

    public Triangulo(String nombre, String color,
                     int base, int altura,
                     int ladoA, int ladoB, int ladoC) {

        super(nombre, color);

        this.base = base;
        this.altura = altura;
        this.ladoA = ladoA;
        this.ladoB = ladoB;
        this.ladoC = ladoC;
    }

    @Override
    public int calcularPerimetro() {
        return ladoA + ladoB + ladoC;
    }

    @Override
    public double calcularArea() {
        return (double) base * altura / 2;
    }

}
