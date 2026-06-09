package com.mycompany.mavenproject1.encapsulamiento;

public class EjemploEncapsulamiento {

    public static void main(String[] args) {
        System.out.println("=== ENCAPSULAMIENTO ===");

        CuentaBancaria cuenta = new CuentaBancaria("Juan Pérez", "1234-5678", 1000.0);

        System.out.println("\n--- Estado inicial ---");
        cuenta.mostrarInfo();

        System.out.println("\n--- Operaciones ---");
        cuenta.depositar(500.0);
        cuenta.mostrarInfo();

        cuenta.retirar(200.0);
        cuenta.mostrarInfo();

        System.out.println("\n--- Intento de retiro inválido ---");
        cuenta.retirar(2000.0);

        System.out.println("\n--- Acceso controlado ---");
        System.out.println("Titular: " + cuenta.getTitular());
        System.out.println("Saldo actual: $" + cuenta.getSaldo());

        System.out.println("\nLos atributos son privados:");
        System.out.println("- titular, numeroCuenta, saldo no son accesibles directamente");
        System.out.println("- Solo se accede mediante getters y setters con validaciones");
    }
}
