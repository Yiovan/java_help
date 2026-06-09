package com.mycompany.mavenproject1.herencia;

public class Perro extends Animal {
    private String raza;

    public Perro(String nombre, int edad, String raza) {
        super(nombre, edad);
        this.raza = raza;
    }

    public void ladrar() {
        System.out.println(nombre + " dice: ¡Guau guau!");
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Raza: " + raza + " | Tipo: Perro");
    }
}
