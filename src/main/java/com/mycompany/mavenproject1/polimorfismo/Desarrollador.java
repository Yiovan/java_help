package com.mycompany.mavenproject1.polimorfismo;

public class Desarrollador extends Empleado {
    private int proyectosCompletados;

    public Desarrollador(String nombre, double salarioBase, int proyectosCompletados) {
        super(nombre, salarioBase);
        this.proyectosCompletados = proyectosCompletados;
    }

    @Override
    public double calcularSalario() {
        return salarioBase + (proyectosCompletados * 200);
    }

    @Override
    public void trabajar() {
        System.out.println(nombre + " está escribiendo código.");
    }

    public void programar() {
        System.out.println(nombre + " está programando en Java.");
    }
}
