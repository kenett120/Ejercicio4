package Model;

/**
 * Universidad del Valle de Guatemala
 * CC2008 - Introducción a la Programación Orientada a Objetos
 * Semestre II, 2025
 * Estudiante: Kenett Ortega
 * Carnet: 25777
 * Fecha: 28/09/2025
 *
 * Descripción: Clase Explorador, un tipo de jugador especializado
 * en exploración. Implementa los métodos elegirAccion y tomarTurno
 * atacando a enemigos vivos.
 */

public class Item {
    private String nombre;
    private int valor;

    public Item(String nombre, int valor) {
        this.nombre = nombre;
        this.valor = valor;
    }

    public String getNombre() {
        return nombre;
    }

    public int getValor() {
        return valor;
    }

    @Override
    public String toString() {
        return nombre + " (valor: " + valor + ")";
    }
}
