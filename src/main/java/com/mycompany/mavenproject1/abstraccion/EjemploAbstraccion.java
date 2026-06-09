package com.mycompany.mavenproject1.abstraccion;

public class EjemploAbstraccion {

    public static void main(String[] args) {
        System.out.println("=== ABSTRACCIÓN ===");

        Circulo circulo = new Circulo("Rojo", 5.0);
        Rectangulo rectangulo = new Rectangulo("Azul", 4.0, 6.0);

        System.out.println("--- Círculo ---");
        circulo.mostrarColor();
        System.out.println(circulo);
        System.out.printf("Área: %.2f%n", circulo.calcularArea());
        System.out.printf("Perímetro: %.2f%n", circulo.calcularPerimetro());

        System.out.println("\n--- Rectángulo ---");
        rectangulo.mostrarColor();
        System.out.println(rectangulo);
        System.out.printf("Área: %.2f%n", rectangulo.calcularArea());
        System.out.printf("Perímetro: %.2f%n", rectangulo.calcularPerimetro());

        System.out.println("\nFiguraGeometrica es abstracta:");
        System.out.println("- Define calcularArea() y calcularPerimetro() sin implementación");
        System.out.println("- Circulo y Rectangulo implementan esos métodos a su manera");
    }
}
