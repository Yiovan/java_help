package com.mycompany.mavenproject1;

import java.util.Arrays;
import java.util.Scanner;

public class EjemploArreglos {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== EJEMPLO: Arreglos y Matrices ===");

        System.out.print("¿Cuántos elementos tendrá el arreglo? ");
        int tamanio = sc.nextInt();
        int[] numeros = new int[tamanio];

        System.out.println("Ingresa " + tamanio + " números:");
        for (int i = 0; i < tamanio; i++) {
            System.out.print("Elemento [" + i + "]: ");
            numeros[i] = sc.nextInt();
        }

        System.out.println("\n--- Arreglo original ---");
        System.out.println(Arrays.toString(numeros));

        int suma = 0;
        int max = numeros[0];
        int min = numeros[0];
        for (int num : numeros) {
            suma += num;
            if (num > max) max = num;
            if (num < min) min = num;
        }
        double promedio = (double) suma / tamanio;

        System.out.println("Suma: " + suma);
        System.out.println("Promedio: " + promedio);
        System.out.println("Máximo: " + max);
        System.out.println("Mínimo: " + min);

        int[] copia = Arrays.copyOf(numeros, tamanio);
        Arrays.sort(copia);
        System.out.println("\n--- Arreglo ordenado ---");
        System.out.println(Arrays.toString(copia));

        System.out.print("\n¿Qué número quieres buscar? ");
        int buscar = sc.nextInt();
        int posicion = -1;
        for (int i = 0; i < tamanio; i++) {
            if (numeros[i] == buscar) {
                posicion = i;
                break;
            }
        }
        if (posicion != -1) {
            System.out.println("Encontrado en la posición: " + posicion);
        } else {
            System.out.println("No encontrado.");
        }

        System.out.println("\n--- Matriz 3x3 ---");
        int[][] matriz = new int[3][3];
        int valor = 1;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                matriz[i][j] = valor++;
            }
        }
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }

        int sumaDiagonal = 0;
        for (int i = 0; i < 3; i++) {
            sumaDiagonal += matriz[i][i];
        }
        System.out.println("Suma diagonal principal: " + sumaDiagonal);

        sc.close();
    }
}
