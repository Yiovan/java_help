package com.mycompany.mavenproject1;

import java.util.Scanner;

public class EjemploBucles {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== EJEMPLO: Bucles (for, while, do-while) ===");

        System.out.print("Ingresa un número entero positivo: ");
        int n = sc.nextInt();

        System.out.println("\n--- Tabla de multiplicar del " + n + " (for) ---");
        for (int i = 1; i <= 10; i++) {
            System.out.println(n + " x " + i + " = " + (n * i));
        }

        System.out.println("\n--- Factorial de " + n + " (for) ---");
        long factorial = 1;
        for (int i = 1; i <= n; i++) {
            factorial *= i;
        }
        System.out.println(n + "! = " + factorial);

        System.out.println("\n--- Secuencia Fibonacci hasta " + n + " términos (while) ---");
        int a = 0, b = 1, contador = 0;
        while (contador < n) {
            System.out.print(a + " ");
            int temp = a + b;
            a = b;
            b = temp;
            contador++;
        }
        System.out.println();

        System.out.println("\n--- Suma de dígitos (do-while) ---");
        System.out.print("Ingresa otro número: ");
        int numero = sc.nextInt();
        int sumaDigitos = 0;
        int tempNum = Math.abs(numero);
        do {
            sumaDigitos += tempNum % 10;
            tempNum /= 10;
        } while (tempNum > 0);
        System.out.println("Suma de dígitos de " + numero + " = " + sumaDigitos);

        System.out.println("\n--- Números pares del 1 al " + n + " (for con if) ---");
        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0) {
                System.out.print(i + " ");
            }
        }
        System.out.println();

        sc.close();
    }
}
