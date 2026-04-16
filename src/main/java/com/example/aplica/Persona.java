package com.example.aplica;

public class Persona {
    String nombre;
    String apellido;

    // Constructor vacío
    Persona() {
    }

    // Constructor con parámetros
    Persona(String nombre, String apellido) {
        this.nombre = nombre;
        this.apellido = apellido;
    }

    // Método para mostrar datos
    void mostrarPersona() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Apellido: " + apellido);
    }

    // 🔥 Método para mostrar el objeto bonito
    @Override
    public String toString() {
        return "Persona{nombre='" + nombre + "', apellido='" + apellido + "'}";
    }

    public static void main(String[] args) {

        Persona persona1 = new Persona();
        persona1.nombre = "karen";
        persona1.apellido = "Castellares";
        persona1.mostrarPersona();

        Persona persona2 = new Persona();
        persona2.nombre = "Rafael";
        persona2.apellido = "Huancahuari";
        persona2.mostrarPersona();

        System.out.println("------ explicando this---");

        Persona persona3 = new Persona("Mateo", "Castellares");
        persona3.mostrarPersona();
        System.out.println(persona3); // ahora se verá bonito

        Persona persona4 = new Persona("Rosa", "Castro");
        persona4.mostrarPersona();
        System.out.println(persona4); // ahora se verá bonito
    }
}