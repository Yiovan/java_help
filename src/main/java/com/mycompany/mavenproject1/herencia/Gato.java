package com.mycompany.mavenproject1.herencia;

public class Gato extends Animal {
    private boolean esDomestico;

    public Gato(String nombre, int edad, boolean esDomestico) {
        super(nombre, edad);
        this.esDomestico = esDomestico;
    }

    public void maullar() {
        System.out.println(nombre + " dice: ¡Miau miau!");
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Doméstico: " + esDomestico + " | Tipo: Gato");
    }
}
