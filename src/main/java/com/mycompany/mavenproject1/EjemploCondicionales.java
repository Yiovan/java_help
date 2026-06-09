package com.mycompany.mavenproject1;

import java.util.Scanner;

public class EjemploCondicionales {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== EJEMPLO: Condicionales (if/else, switch) ===");

        System.out.print("Ingresa un número entero: ");
        int num = sc.nextInt();

        if (num > 0) {
            System.out.println("El número es POSITIVO.");
        } else if (num < 0) {
            System.out.println("El número es NEGATIVO.");
        } else {
            System.out.println("El número es CERO.");
        }

        if (num % 2 == 0) {
            System.out.println("El número es PAR.");
        } else {
            System.out.println("El número es IMPAR.");
        }

        boolean esPrimo = true;
        if (num <= 1) {
            esPrimo = false;
        } else {
            for (int i = 2; i <= Math.sqrt(num); i++) {
                if (num % i == 0) {
                    esPrimo = false;
                    break;
                }
            }
        }
        System.out.println("¿Es primo? " + esPrimo);

        System.out.println("\n--- Switch: Día de la semana ---");
        System.out.print("Ingresa un número del 1 al 7: ");
        int dia = sc.nextInt();

        String nombreDia = switch (dia) {
            case 1 -> "Lunes";
            case 2 -> "Martes";
            case 3 -> "Miércoles";
            case 4 -> "Jueves";
            case 5 -> "Viernes";
            case 6 -> "Sábado";
            case 7 -> "Domingo";
            default -> "Día inválido";
        };
        System.out.println("Día: " + nombreDia);

        System.out.println("\n--- Calculadora simple ---");
        System.out.print("Ingresa el primer número: ");
        double a = sc.nextDouble();
        System.out.print("Ingresa el operador (+, -, *, /): ");
        char op = sc.next().charAt(0);
        System.out.print("Ingresa el segundo número: ");
        double b = sc.nextDouble();

        double resultado = switch (op) {
            case '+' -> a + b;
            case '-' -> a - b;
            case '*' -> a * b;
            case '/' -> (b != 0) ? a / b : Double.NaN;
            default -> Double.NaN;
        };

        if (Double.isNaN(resultado)) {
            System.out.println("Operación inválida o división por cero.");
        } else {
            System.out.println("Resultado: " + a + " " + op + " " + b + " = " + resultado);
        }

        sc.close();
    }
}
