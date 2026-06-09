package com.mycompany.mavenproject1.polimorfismo;

public class EjemploPolimorfismo {

    public static void main(String[] args) {
        System.out.println("=== POLIMORFISMO ===");

        Empleado[] empleados = new Empleado[3];
        empleados[0] = new Empleado("Carlos", 1500);
        empleados[1] = new Gerente("Ana", 2000, 800);
        empleados[2] = new Desarrollador("Luis", 1800, 5);

        System.out.println("--- Mismo método, distintos comportamientos ---");
        for (Empleado e : empleados) {
            e.trabajar();
            e.mostrarInfo();
            System.out.println();
        }

        System.out.println("--- Casting y métodos específicos ---");
        for (Empleado e : empleados) {
            if (e instanceof Gerente g) {
                g.dirigir();
            } else if (e instanceof Desarrollador d) {
                d.programar();
            } else {
                System.out.println(e.nombre + " es un empleado general.");
            }
        }

        System.out.println("\nPolimorfismo: una misma referencia (Empleado)");
        System.out.println("puede comportarse como Gerente, Desarrollador o Empleado");
        System.out.println("dependiendo del objeto real que contenga.");
    }
}
