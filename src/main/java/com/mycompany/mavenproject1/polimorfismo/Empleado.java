package com.mycompany.mavenproject1.polimorfismo;

public class Empleado {
    protected String nombre;
    protected double salarioBase;

    public Empleado(String nombre, double salarioBase) {
        this.nombre = nombre;
        this.salarioBase = salarioBase;
    }

    public double calcularSalario() {
        return salarioBase;
    }

    public void trabajar() {
        System.out.println(nombre + " está trabajando.");
    }

    public void mostrarInfo() {
        System.out.println("Empleado: " + nombre
                + " | Salario: $" + String.format("%.2f", calcularSalario()));
    }
}
