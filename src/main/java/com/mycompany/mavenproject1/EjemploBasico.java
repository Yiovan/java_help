package com.mycompany.mavenproject1;

import java.util.Scanner;

public class EjemploBasico {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== EJEMPLO BÁSICO: Variables y Operadores ===");

        System.out.print("Ingresa tu nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Ingresa tu edad: ");
        int edad = sc.nextInt();

        System.out.print("Ingresa tu altura (en metros): ");
        double altura = sc.nextDouble();

        int edadEnDias = edad * 365;
        boolean esMayor = edad >= 18;

        System.out.println("\n--- Resultados ---");
        System.out.println("Hola " + nombre + ", tienes " + edad + " años.");
        System.out.println("Has vivido aproximadamente " + edadEnDias + " días.");
        System.out.println("Altura: " + altura + " m");
        System.out.println("¿Eres mayor de edad? " + esMayor);

        if (esMayor) {
            System.out.println("Puedes votar.");
        } else {
            System.out.println("No puedes votar aún.");
        }

        double imc = 70 / (altura * altura);
        System.out.printf("Si pesaras 70kg, tu IMC sería: %.2f%n", imc);

        sc.close();
    }
}
