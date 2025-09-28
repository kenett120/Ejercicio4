package Model;

import java.util.List;

/**
 * Universidad del Valle de Guatemala
 * CC2008 - Introducción a la Programación Orientada a Objetos
 * Semestre II, 2025
 * Estudiante: Kenett Ortega
 * Carnet: 25777
 * Fecha: 28/09/2025
 *
 * Descripción: Clase abstracta que representa a un jugador.
 * Hereda de Combatiente e incluye un inventario de ítems.
 * Define el método abstracto elegirAccion que deben implementar
 * sus subclases.
 */

public abstract class Jugador extends Combatiente {
    protected List<Item> inventario;

    public Jugador(String nombre, int vida, int ataque, List<Item> inventario) {
        super(nombre, vida, ataque);
        this.inventario = inventario;
    }

    public void usarItem(Item item) {
        if (inventario.contains(item)) {
            recibirDanio(-item.getValor()); // recupera vida usando negativo
            inventario.remove(item);
            System.out.println(getNombre() + " usó " + item.getNombre() + " y recuperó " + item.getValor() + " de vida.");
        } else {
            System.out.println("El item no está en el inventario.");
        }
    }

    public List<Item> getInventario() {
        return inventario;
    }

    /**
     * Cada jugador debe implementar cómo elige su acción.
     * @param batalla La batalla en curso.
     * @return Descripción de la acción realizada.
     */
    public abstract String elegirAccion(Batalla batalla);
}
