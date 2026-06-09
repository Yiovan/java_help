package com.mycompany.mavenproject1;

import com.mycompany.mavenproject1.herencia.EjemploHerencia;
import com.mycompany.mavenproject1.abstraccion.EjemploAbstraccion;
import com.mycompany.mavenproject1.encapsulamiento.EjemploEncapsulamiento;
import com.mycompany.mavenproject1.polimorfismo.EjemploPolimorfismo;
import java.util.Scanner;

public class Mavenproject1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n=== MENÚ DE EJEMPLOS ===");
            System.out.println("1. Básico (variables, operadores)");
            System.out.println("2. Condicionales (if/else, switch)");
            System.out.println("3. Bucles (for, while, do-while)");
            System.out.println("4. Arreglos y Matrices");
            System.out.println("5. Cadenas (String)");
            System.out.println("6. Herencia");
            System.out.println("7. Abstracción");
            System.out.println("8. Encapsulamiento");
            System.out.println("9. Polimorfismo");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1 -> EjemploBasico.main(args);
                case 2 -> EjemploCondicionales.main(args);
                case 3 -> EjemploBucles.main(args);
                case 4 -> EjemploArreglos.main(args);
                case 5 -> EjemploStrings.main(args);
                case 6 -> EjemploHerencia.main(args);
                case 7 -> EjemploAbstraccion.main(args);
                case 8 -> EjemploEncapsulamiento.main(args);
                case 9 -> EjemploPolimorfismo.main(args);
                case 0 -> System.out.println("¡Hasta luego!");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);

        sc.close();
    }
}
