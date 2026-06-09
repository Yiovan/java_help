package com.mycompany.mavenproject1.herencia;

public class EjemploHerencia {

    public static void main(String[] args) {
        System.out.println("=== HERENCIA ===");

        Perro perro = new Perro("Max", 3, "Labrador");
        Gato gato = new Gato("Luna", 2, true);

        System.out.println("\n--- Perro ---");
        perro.mostrarInfo();
        perro.comer();
        perro.ladrar();

        System.out.println("\n--- Gato ---");
        gato.mostrarInfo();
        gato.dormir();
        gato.maullar();

        System.out.println("\nEl perro y el gato heredan de Animal: ");
        System.out.println("- Atributos: nombre, edad");
        System.out.println("- Métodos: comer(), dormir(), mostrarInfo()");
        System.out.println("Cada uno sobrescribe mostrarInfo() con su propio comportamiento.");
    }
}
