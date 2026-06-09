package com.mycompany.mavenproject1.encapsulamiento;

public class CuentaBancaria {
    private String titular;
    private String numeroCuenta;
    private double saldo;
    private static final double SALDO_MINIMO = 50.0;

    public CuentaBancaria(String titular, String numeroCuenta, double saldoInicial) {
        this.titular = titular;
        this.numeroCuenta = numeroCuenta;
        if (saldoInicial >= SALDO_MINIMO) {
            this.saldo = saldoInicial;
        } else {
            this.saldo = SALDO_MINIMO;
            System.out.println("Saldo inicial ajustado al mínimo: $" + SALDO_MINIMO);
        }
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        if (titular != null && !titular.trim().isEmpty()) {
            this.titular = titular;
        }
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
            System.out.println("Depósito de $" + monto + " exitoso.");
        } else {
            System.out.println("El monto a depositar debe ser positivo.");
        }
    }

    public boolean retirar(double monto) {
        if (monto <= 0) {
            System.out.println("El monto a retirar debe ser positivo.");
            return false;
        }
        if (saldo - monto < SALDO_MINIMO) {
            System.out.println("No puedes retirar $" + monto
                    + ". Debes mantener un saldo mínimo de $" + SALDO_MINIMO);
            return false;
        }
        saldo -= monto;
        System.out.println("Retiro de $" + monto + " exitoso.");
        return true;
    }

    public void mostrarInfo() {
        System.out.println("Titular: " + titular
                + " | Cuenta: " + numeroCuenta
                + " | Saldo: $" + String.format("%.2f", saldo));
    }
}
