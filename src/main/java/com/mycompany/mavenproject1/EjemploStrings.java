package com.mycompany.mavenproject1;

import java.util.Scanner;

public class EjemploStrings {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== EJEMPLO: Cadenas (String) ===");

        System.out.print("Ingresa una frase u oración: ");
        String texto = sc.nextLine();

        System.out.println("\n--- Información de la cadena ---");
        System.out.println("Texto original: \"" + texto + "\"");
        System.out.println("Longitud: " + texto.length() + " caracteres");
        System.out.println("En mayúsculas: " + texto.toUpperCase());
        System.out.println("En minúsculas: " + texto.toLowerCase());

        String reverso = new StringBuilder(texto).reverse().toString();
        System.out.println("Al revés: " + reverso);

        boolean esPalindromo = texto.replace(" ", "").equalsIgnoreCase(
                new StringBuilder(texto.replace(" ", "")).reverse().toString());
        System.out.println("¿Es palíndromo? " + esPalindromo);

        System.out.println("\n--- Conteo de vocales ---");
        int vocales = 0, consonantes = 0;
        for (char c : texto.toLowerCase().toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                if ("aeiou".indexOf(c) != -1) {
                    vocales++;
                } else {
                    consonantes++;
                }
            }
        }
        System.out.println("Vocales: " + vocales);
        System.out.println("Consonantes: " + consonantes);

        System.out.println("\n--- Separar palabras ---");
        String[] palabras = texto.trim().split("\\s+");
        System.out.println("Número de palabras: " + palabras.length);
        for (int i = 0; i < palabras.length; i++) {
            System.out.println("Palabra " + (i + 1) + ": " + palabras[i]);
        }

        System.out.print("\n--- Buscar subcadena ---\nIngresa una palabra a buscar: ");
        String subcadena = sc.nextLine();
        if (texto.toLowerCase().contains(subcadena.toLowerCase())) {
            int idx = texto.toLowerCase().indexOf(subcadena.toLowerCase());
            System.out.println("Encontrada en la posición: " + idx);
        } else {
            System.out.println("No encontrada.");
        }

        sc.close();
    }
}
